import argparse
import json
import os
import subprocess
import sys

import boto3
from botocore.exceptions import BotoCoreError, ClientError

from tools import _list_advertisers, _week_range_kst

INVOKE_TIMEOUT_SEC = 960
STATUS_LABEL = {
    "ready": "검수 대기(정상)",
    "needs_review": "사람 검토 필요(분석 안전장치 미통과)",
    "skipped_no_data": "건너뜀(지난주 데이터 없음)",
    "skipped_error": "건너뜀(조회 실패)",
}


def _env(name, default=""):
    return (os.getenv(name) or "").strip() or default


def _service_ids(raw):
    ids = []
    for part in (raw or "").split(","):
        part = part.strip()
        if part:
            ids.append(int(part))
    if not ids:
        raise SystemExit("대상 서비스가 없습니다 (--services 또는 POC_SERVICE_IDS)")
    return ids


def _advertisers():
    result = _list_advertisers()
    if result.get("status") != "success":
        raise SystemExit(f"list_advertisers 실패: {result}")
    out = {}
    for a in result["advertisers"]:
        out[a["service_id"]] = {
            "name": a.get("name"),
            "ncids": [c["service_naver_customer_id"] for c in a.get("naver_customers", [])],
        }
    return out


def _invoke_cloud(service_id):
    prompt = (
        f"광고주(서비스) {service_id}의 지난주 검수 패키지를 만들어줘. "
        "list_advertisers로 해당 서비스의 네이버 계정을 확인한 뒤 compose_review를 실행하고, "
        "결과 상태·패키지 위치·narrative를 보고해줘."
    )
    try:
        proc = subprocess.run(
            [".venv/bin/agentcore", "invoke", json.dumps({"prompt": prompt}, ensure_ascii=False)],
            capture_output=True,
            text=True,
            timeout=INVOKE_TIMEOUT_SEC,
        )
    except subprocess.TimeoutExpired:
        return False, f"invoke 타임아웃({INVOKE_TIMEOUT_SEC}s): service {service_id}"
    except OSError as err:
        return False, f"invoke 실행 실패: {err}"
    return proc.returncode == 0, (proc.stdout or "") + (proc.stderr or "")


def _run_local(service_id, adv):
    from report import _compose_review

    info = adv.get(service_id)
    if not info or not info["ncids"]:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "unknown_service",
            "message": "list_advertisers 결과에 없는 서비스이거나 네이버 계정이 없습니다",
        }
    return _compose_review(service_id, info["ncids"])


def _collect(s3, bucket, week_start, week_end, service_ids):
    prefix = _env("S3_REVIEW_PREFIX", "agentic-poc/reviews/").rstrip("/") + "/"
    packages = {}
    errors = []
    for sid in service_ids:
        key = f"{prefix}{week_start}_{week_end}/svc{sid}.json"
        try:
            obj = s3.get_object(Bucket=bucket, Key=key)
            packages[sid] = json.loads(obj["Body"].read())
        except ClientError as err:
            packages[sid] = None
            if err.response.get("Error", {}).get("Code") != "NoSuchKey":
                errors.append(f"패키지 수집 실패(service {sid}): {str(err)[:200]}")
        except BotoCoreError as err:
            packages[sid] = None
            errors.append(f"패키지 수집 실패(service {sid}): {str(err)[:200]}")
    return packages, errors


def _resign(s3, bucket, key, expires):
    return s3.generate_presigned_url(
        "get_object", Params={"Bucket": bucket, "Key": key}, ExpiresIn=expires
    )


def _build_email(packages, adv, week_start, week_end, s3, bucket, expires):
    lines = [
        f"[딸깍 PoC] 주간 성과 검수 패키지 — {week_start} ~ {week_end}",
        "",
        "아래 내용을 검수한 뒤 이상이 없으면 광고주 발송을 진행해 주세요.",
        "발송은 사람이 직접 합니다(자동 발송 없음).",
        f"xlsx 링크 유효기간: {expires // 3600}시간",
        "",
    ]
    for sid, pkg in packages.items():
        name = (adv.get(sid) or {}).get("name") or "이름 미확인"
        lines.append(f"■ {name} (service {sid})")
        if pkg is None:
            lines.append("  - 패키지 없음: 이번 실행에서 생성되지 않았습니다. 실행 로그를 확인하세요.")
            lines.append("")
            continue
        status = pkg.get("review_status")
        lines.append(f"  - 상태: {STATUS_LABEL.get(status, status)}")
        analysis = pkg.get("analysis") or {}
        if status == "ready":
            lines.append("  - AI 분석:")
            for row in (analysis.get("narrative") or "").splitlines():
                lines.append(f"      {row}")
        else:
            reason = analysis.get("message") or json.dumps(analysis.get("reason"), ensure_ascii=False)
            lines.append(f"  - 사유: {reason}")
        xlsx = pkg.get("xlsx")
        if xlsx and xlsx.get("s3_key"):
            url = _resign(s3, bucket, xlsx["s3_key"], expires)
            lines.append(f"  - xlsx: {url}")
        elif pkg.get("xlsx_error"):
            lines.append(f"  - xlsx 생성 실패: {pkg['xlsx_error'].get('message')}")
        lines.append("")
    return "\n".join(lines)


def _send_email(subject, body):
    sender = _env("REVIEW_NOTIFY_FROM")
    to = _env("REVIEW_NOTIFY_TO")
    if not sender or not to:
        raise SystemExit("REVIEW_NOTIFY_FROM/REVIEW_NOTIFY_TO가 설정되지 않았습니다")
    ses = boto3.client("sesv2", region_name=_env("AWS_REGION", "ap-northeast-2"))
    resp = ses.send_email(
        FromEmailAddress=sender,
        Destination={"ToAddresses": [to]},
        Content={
            "Simple": {
                "Subject": {"Data": subject, "Charset": "UTF-8"},
                "Body": {"Text": {"Data": body, "Charset": "UTF-8"}},
            }
        },
    )
    return resp["MessageId"], to


def main():
    parser = argparse.ArgumentParser(description="주간 검수 패키지 실행·수집·알림 러너 (에이전트 밖)")
    parser.add_argument("--mode", choices=["cloud", "local", "collect"], default="cloud")
    parser.add_argument("--services", default="")
    parser.add_argument("--skip-email", action="store_true")
    args = parser.parse_args()

    service_ids = _service_ids(args.services or _env("POC_SERVICE_IDS"))
    week_start, week_end = (v[:10] for v in _week_range_kst(1))
    bucket = _env("S3_BUCKET")
    if not bucket:
        raise SystemExit("S3_BUCKET이 설정되지 않았습니다")
    expires = int(_env("REVIEW_URL_EXPIRES_SEC", "86400"))

    print(f"대상: {service_ids} / 기간: {week_start}~{week_end} / 모드: {args.mode}")
    adv = _advertisers()

    failures = []
    if args.mode == "cloud":
        for sid in service_ids:
            print(f"\n→ invoke service {sid} ...")
            ok, output = _invoke_cloud(sid)
            print(output[-1500:])
            if not ok:
                failures.append(f"invoke 실패: service {sid}")
    elif args.mode == "local":
        for sid in service_ids:
            print(f"\n→ local compose_review service {sid} ...")
            result = _run_local(sid, adv)
            print(json.dumps({k: result.get(k) for k in ("status", "review_status", "package_key", "xlsx_key", "reason")}, ensure_ascii=False))
            if result.get("status") != "success":
                failures.append(f"compose_review 실패: service {sid} — {result.get('message')}")

    s3 = boto3.client("s3", region_name=_env("AWS_REGION", "ap-northeast-2"))
    packages, collect_errors = _collect(s3, bucket, week_start, week_end, service_ids)
    failures.extend(collect_errors)
    missing = [sid for sid, pkg in packages.items() if pkg is None]
    if missing:
        failures.append(f"패키지 없음: {missing}")

    print("\n=== 수집 결과 ===")
    for sid, pkg in packages.items():
        status = pkg.get("review_status") if pkg else "패키지 없음"
        print(f"  service {sid}: {status}")

    if not args.skip_email:
        subject = f"[딸깍 PoC] 주간 검수 요청 {week_start}~{week_end} (광고주 {len(service_ids)}건)"
        try:
            body = _build_email(packages, adv, week_start, week_end, s3, bucket, expires)
            message_id, to = _send_email(subject, body)
            print(f"\n검수 알림 발송 완료 → {to} (SES MessageId: {message_id})")
        except (BotoCoreError, ClientError) as err:
            failures.append(f"검수 알림 발송 실패: {str(err)[:200]}")

    if failures:
        print("\n실패 항목:")
        for f in failures:
            print(f"  - {f}")
        sys.exit(1)
    print("\n전체 완료")


if __name__ == "__main__":
    main()
