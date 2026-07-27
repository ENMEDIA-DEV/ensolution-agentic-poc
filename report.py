import json
import os
import re
from datetime import datetime

import boto3
from botocore.exceptions import BotoCoreError, ClientError
from strands import tool

from analysis import _analyze_performance, cached_analysis
from ddalkkak import DdalkkakError
from tools import KST, _error_payload, _get_client, _week_range_kst

XLSX_MAGIC = b"PK\x03\x04"
XLSX_MIN_BYTES = 500
XLSX_CONTENT_TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
PRESIGN_EXPIRES_SEC = 3600
DEFAULT_XLSX_NAME = "주간 성과 리포트(PoC)"
DEFAULT_ORDERS = {
    "dailyOrder": 1,
    "impCntOrder": 1,
    "clkCntOrder": 2,
    "ctrOrder": 3,
    "cpcOrder": 4,
    "totalAmtOrder": 5,
    "ccntOrder": 6,
    "crtoOrder": 7,
    "convAmtOrder": 8,
    "rorOrder": 9,
}
ORDER_KEYS = [
    "impCntOrder", "clkCntOrder", "ctrOrder", "cpcOrder", "totalAmtOrder",
    "avgRnkOrder", "viewCntOrder", "ccntOrder", "crtoOrder", "convAmtOrder",
    "rorOrder", "cpConvOrder", "dailyOrder", "weeklyOrder", "dayOrder",
    "hourOrder", "monthlyOrder", "quarterlyOrder",
]
DATE_RE = re.compile(r"^\d{4}-\d{2}-\d{2}$")

_s3_client = None
_xlsx_cache: dict[int, dict] = {}


def _s3():
    global _s3_client
    if _s3_client is None:
        region = (os.getenv("AWS_REGION") or "").strip() or "ap-northeast-2"
        _s3_client = boto3.client("s3", region_name=region)
    return _s3_client


def _bucket() -> str:
    return os.getenv("S3_BUCKET", "").strip()


def _xlsx_prefix() -> str:
    return ((os.getenv("S3_PREFIX") or "").strip() or "agentic-poc/reports/").rstrip("/") + "/"


def _review_prefix() -> str:
    return ((os.getenv("S3_REVIEW_PREFIX") or "").strip() or "agentic-poc/reviews/").rstrip("/") + "/"


def _invalid(service_id, message) -> dict:
    return {
        "status": "error",
        "service_id": service_id,
        "error_type": "invalid_input",
        "message": message,
    }


def _resolve_dates(service_id, start_at, end_at):
    if bool(start_at) != bool(end_at):
        return None, None, _invalid(service_id, "start_at과 end_at은 함께 지정해야 합니다")
    if not start_at:
        week_start, week_end = _week_range_kst(1)
        return week_start[:10], week_end[:10], None
    for label, value in (("start_at", start_at), ("end_at", end_at)):
        if not isinstance(value, str) or not DATE_RE.match(value):
            return None, None, _invalid(service_id, f"{label}은 yyyy-MM-dd 형식이어야 합니다: {value!r}")
        try:
            datetime.strptime(value, "%Y-%m-%d")
        except ValueError:
            return None, None, _invalid(service_id, f"{label}이 유효한 날짜가 아닙니다: {value!r}")
    if start_at > end_at:
        return None, None, _invalid(service_id, "start_at이 end_at보다 늦습니다")
    return start_at, end_at, None


def _snc_from_config(cfg, ncids):
    entries = []
    for c in cfg.get("serviceNaverCustomers") or []:
        if not isinstance(c, dict):
            continue
        nested = c.get("serviceNaverCustomer")
        cid = nested.get("id") if isinstance(nested, dict) else c.get("serviceNaverCustomerId")
        if cid is None:
            continue
        entries.append(
            {
                "serviceNaverCustomerId": cid,
                "bizmoneyOrder": c.get("bizmoneyOrder"),
                "exhaustOrder": c.get("exhaustOrder"),
            }
        )
    if entries:
        return entries
    return [
        {"serviceNaverCustomerId": cid, "bizmoneyOrder": 1, "exhaustOrder": 2}
        for cid in ncids
    ]


def _build_xlsx_payload(service_id, ncids, report_id, start_d, end_d):
    if report_id is None:
        payload = {
            "serviceNaverCustomers": [
                {"serviceNaverCustomerId": cid, "bizmoneyOrder": 1, "exhaustOrder": 2}
                for cid in ncids
            ],
            "startAt": start_d,
            "endAt": end_d,
            "name": DEFAULT_XLSX_NAME,
        }
        payload.update(DEFAULT_ORDERS)
        return payload, None
    try:
        cfg = _get_client().get_report(service_id, report_id)
    except DdalkkakError as err:
        return None, {**_error_payload(service_id, err), "stage": "report_config"}
    if not isinstance(cfg, dict):
        return None, {
            "status": "error",
            "service_id": service_id,
            "error_type": "unexpected_response",
            "stage": "report_config",
            "message": "리포트 설정 응답이 객체 형식이 아닙니다",
        }
    orders = {k: cfg.get(k) for k in ORDER_KEYS if cfg.get(k) is not None}
    if not orders:
        orders = dict(DEFAULT_ORDERS)
    name = cfg.get("name")
    payload = {
        "serviceNaverCustomers": _snc_from_config(cfg, ncids),
        "startAt": start_d,
        "endAt": end_d,
        "name": name if isinstance(name, str) and name.strip() else DEFAULT_XLSX_NAME,
    }
    payload.update(orders)
    return payload, None


def _upload_s3(key, body, content_type):
    _s3().put_object(Bucket=_bucket(), Key=key, Body=body, ContentType=content_type)


def _presign(key):
    try:
        url = _s3().generate_presigned_url(
            "get_object",
            Params={"Bucket": _bucket(), "Key": key},
            ExpiresIn=PRESIGN_EXPIRES_SEC,
        )
        return url, None
    except (BotoCoreError, ClientError) as err:
        return None, f"presigned URL 생성 실패: {str(err)[:200]}"


def _generate_xlsx_report(service_id, service_naver_customer_ids, report_id=None, start_at=None, end_at=None) -> dict:
    if not service_naver_customer_ids:
        return _invalid(service_id, "service_naver_customer_ids가 비어있습니다")
    start_d, end_d, date_err = _resolve_dates(service_id, start_at, end_at)
    if date_err:
        return date_err
    if not _bucket():
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "s3_not_configured",
            "message": "S3_BUCKET이 설정되지 않았습니다",
        }
    payload, build_err = _build_xlsx_payload(service_id, service_naver_customer_ids, report_id, start_d, end_d)
    if build_err:
        return build_err
    try:
        binary = _get_client().report_xlsx(service_id, payload)
    except DdalkkakError as err:
        return {**_error_payload(service_id, err), "stage": "xlsx"}
    if not isinstance(binary, bytes) or not binary.startswith(XLSX_MAGIC) or len(binary) < XLSX_MIN_BYTES:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "invalid_xlsx_response",
            "stage": "xlsx",
            "message": f"xlsx 응답이 엑셀 형식이 아닙니다 (크기 {len(binary) if isinstance(binary, bytes) else 'N/A'}바이트)",
        }
    run_date = datetime.now(KST).date().isoformat()
    key = f"{_xlsx_prefix()}{run_date}/svc{service_id}/week_{start_d}_{end_d}.xlsx"
    try:
        _upload_s3(key, binary, XLSX_CONTENT_TYPE)
    except (BotoCoreError, ClientError) as err:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "s3_upload_failed",
            "stage": "s3",
            "message": f"S3 업로드 실패: {str(err)[:200]}",
        }
    url, presign_err = _presign(key)
    result = {
        "status": "success",
        "service_id": service_id,
        "report_id": report_id,
        "period": {"start": start_d, "end": end_d},
        "s3_bucket": _bucket(),
        "s3_key": key,
        "size_bytes": len(binary),
        "presigned_url": url,
        "presigned_url_expires_sec": PRESIGN_EXPIRES_SEC if url else None,
    }
    if presign_err:
        result["presign_error"] = presign_err
    _xlsx_cache[service_id] = {
        "ncids": sorted(service_naver_customer_ids),
        "report_id": report_id,
        "result": result,
    }
    return result


def _valid_cached_xlsx(service_id, ncids, report_id, start_d, end_d):
    entry = _xlsx_cache.get(service_id)
    if not entry or entry.get("ncids") != sorted(ncids) or entry.get("report_id") != report_id:
        return None
    cached = entry.get("result") or {}
    if cached.get("period") == {"start": start_d, "end": end_d}:
        return cached
    return None


def _valid_cached_analysis(service_id, ncids, start_d):
    cached = cached_analysis(service_id, ncids)
    if not cached:
        return None
    period = (cached.get("period") or {}).get("last_week") or {}
    if period.get("start") == start_d:
        return cached
    return None


def _review_status(analysis_status) -> str:
    return {
        "success": "ready",
        "needs_review": "needs_review",
        "no_data": "skipped_no_data",
    }.get(analysis_status, "skipped_error")


def _compose_review(service_id, service_naver_customer_ids, report_id=None) -> dict:
    if not service_naver_customer_ids:
        return _invalid(service_id, "service_naver_customer_ids가 비어있습니다")
    week_start, week_end = _week_range_kst(1)
    start_d, end_d = week_start[:10], week_end[:10]
    if not _bucket():
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "s3_not_configured",
            "message": "S3_BUCKET이 설정되지 않았습니다",
        }

    analysis = _valid_cached_analysis(service_id, service_naver_customer_ids, start_d)
    if analysis is None:
        analysis = _analyze_performance(service_id, service_naver_customer_ids)
    analysis_status = analysis.get("status")
    review_status = _review_status(analysis_status)

    xlsx = None
    xlsx_error = None
    if analysis_status in ("success", "needs_review"):
        xlsx = _valid_cached_xlsx(service_id, service_naver_customer_ids, report_id, start_d, end_d)
        if xlsx is None:
            xlsx = _generate_xlsx_report(service_id, service_naver_customer_ids, report_id)
        if xlsx.get("status") != "success":
            xlsx_error = {
                "error_type": xlsx.get("error_type"),
                "stage": xlsx.get("stage"),
                "message": xlsx.get("message"),
            }
            xlsx = None

    package = {
        "package_version": 1,
        "service_id": service_id,
        "period": {"start": start_d, "end": end_d},
        "review_status": review_status,
        "analysis": analysis,
        "xlsx": (
            {
                "s3_bucket": xlsx["s3_bucket"],
                "s3_key": xlsx["s3_key"],
                "size_bytes": xlsx["size_bytes"],
                "presigned_url": xlsx.get("presigned_url"),
                "presigned_url_expires_sec": xlsx.get("presigned_url_expires_sec"),
            }
            if xlsx
            else None
        ),
        "xlsx_error": xlsx_error,
        "generated_at": datetime.now(KST).isoformat(),
        "note": "검수 근거는 본 패키지의 analysis(환각 게이트 통과분)와 xlsx다. 채팅 표시 내용은 참고용이다.",
    }
    package_key = f"{_review_prefix()}{start_d}_{end_d}/svc{service_id}.json"
    try:
        _upload_s3(package_key, json.dumps(package, ensure_ascii=False).encode("utf-8"), "application/json")
    except (BotoCoreError, ClientError) as err:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "s3_upload_failed",
            "stage": "review_package",
            "message": f"검수 패키지 업로드 실패: {str(err)[:200]}",
        }

    result = {
        "status": "success",
        "service_id": service_id,
        "review_status": review_status,
        "period": {"start": start_d, "end": end_d},
        "package_bucket": _bucket(),
        "package_key": package_key,
        "xlsx_key": xlsx["s3_key"] if xlsx else None,
    }
    if xlsx_error:
        result["xlsx_error"] = xlsx_error
    if analysis_status == "success":
        result["narrative"] = analysis.get("narrative")
    else:
        result["reason"] = analysis.get("message") or analysis.get("reason")
    return result


@tool
def generate_xlsx_report(
    service_id: int,
    service_naver_customer_ids: list[int],
    report_id: int | None = None,
    start_at: str | None = None,
    end_at: str | None = None,
) -> dict:
    """광고주의 주간 통계 엑셀 리포트를 생성해 S3에 업로드하고 presigned URL을 반환한다.

    Args:
        service_id: 광고주(서비스) 식별자
        service_naver_customer_ids: list_advertisers가 돌려준 service_naver_customer_id 목록
        report_id: 저장된 리포트 설정 id. 생략 시 기본 PoC 템플릿(일별 x 주요 지표)으로 생성
        start_at: 시작일 yyyy-MM-dd. 생략 시 지난주 월요일
        end_at: 종료일 yyyy-MM-dd. 생략 시 지난주 일요일
    """
    return _generate_xlsx_report(service_id, service_naver_customer_ids, report_id, start_at, end_at)


@tool
def compose_review(
    service_id: int,
    service_naver_customer_ids: list[int],
    report_id: int | None = None,
) -> dict:
    """광고주의 지난주 성과 검수 패키지(AI 분석 + xlsx 링크)를 만들어 S3에 저장한다.

    분석·xlsx가 아직 없으면 내부에서 실행한다. 패키지는 코드가 조립하며 검수의 근거가 된다.
    분석이 no_data·error면 xlsx를 만들지 않고 사유만 패키지에 담는다(빈 리포트 금지).

    Args:
        service_id: 광고주(서비스) 식별자
        service_naver_customer_ids: list_advertisers가 돌려준 service_naver_customer_id 목록
        report_id: 저장된 리포트 설정 id. 생략 시 기본 PoC 템플릿 사용
    """
    return _compose_review(service_id, service_naver_customer_ids, report_id)
