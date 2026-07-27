from datetime import datetime, timedelta, timezone

from strands import tool

from config import load_config
from ddalkkak import (
    DdalkkakAuthError,
    DdalkkakBadRequest,
    DdalkkakClient,
    DdalkkakConnectionError,
    DdalkkakError,
    DdalkkakNotFound,
    DdalkkakRateLimited,
    DdalkkakServerError,
)

KST = timezone(timedelta(hours=9))

ALLOWED_METRICS = {
    "impCnt", "clkCnt", "ctr", "cpc", "totalAmt", "avgRnk",
    "viewCnt", "ccnt", "crto", "convAmt", "cpConv", "ror",
}
DEFAULT_METRICS = ["impCnt", "clkCnt", "ctr", "cpc", "totalAmt", "convAmt", "ror"]
WEEKLY_METRICS = ["impCnt", "clkCnt", "ctr", "cpc", "totalAmt", "ccnt", "crto", "convAmt", "ror"]
SUM_KEYS = ["impCnt", "clkCnt", "totalAmt", "ccnt", "convAmt"]
ANOMALY_THRESHOLD_PCT = 30.0
WEEKDAY_KR = ["월", "화", "수", "목", "금", "토", "일"]

_client: DdalkkakClient | None = None


def _get_client() -> DdalkkakClient:
    global _client
    if _client is None:
        _client = DdalkkakClient(load_config())
    return _client


def _week_range_kst(weeks_ago: int) -> tuple[str, str]:
    today = datetime.now(KST).date()
    monday = today - timedelta(days=today.weekday() + 7 * weeks_ago)
    sunday = monday + timedelta(days=6)
    start = datetime(monday.year, monday.month, monday.day, 0, 0, 0, tzinfo=KST)
    end = datetime(sunday.year, sunday.month, sunday.day, 23, 59, 59, tzinfo=KST)
    return start.isoformat(), end.isoformat()


def last_week_range_kst() -> tuple[str, str]:
    return _week_range_kst(1)


def _error_payload(service_id, err: DdalkkakError) -> dict:
    error_types = [
        (DdalkkakRateLimited, "rate_limited"),
        (DdalkkakConnectionError, "naver_unreachable"),
        (DdalkkakAuthError, "forbidden"),
        (DdalkkakNotFound, "not_found"),
        (DdalkkakBadRequest, "bad_request_or_no_data"),
        (DdalkkakServerError, "server_error"),
    ]
    error_type = "unknown"
    for cls, name in error_types:
        if isinstance(err, cls):
            error_type = name
            break
    return {
        "status": "error",
        "service_id": service_id,
        "error_type": error_type,
        "http_status": err.status_code,
        "message": str(err),
    }


def _resolve_metrics(metrics):
    if not metrics:
        return DEFAULT_METRICS, None
    invalid = [m for m in metrics if m not in ALLOWED_METRICS]
    if invalid:
        return None, invalid
    return list(metrics), None


def _list_advertisers(page: int = 0, size: int = 100) -> dict:
    try:
        data = _get_client().list_services(page=page, size=size)
    except DdalkkakError as err:
        return _error_payload(None, err)
    if not isinstance(data, dict):
        return {"status": "no_data", "total": 0, "advertisers": []}
    advertisers = []
    for item in (data.get("content") or []):
        if not isinstance(item, dict):
            continue
        svc = item.get("service") or {}
        advertisers.append(
            {
                "service_id": svc.get("id"),
                "name": svc.get("name"),
                "naver_customers": [
                    {"service_naver_customer_id": c.get("id")}
                    for c in (item.get("serviceNaverCustomers") or [])
                    if isinstance(c, dict)
                ],
            }
        )
    return {
        "status": "success" if advertisers else "no_data",
        "total": data.get("totalElements", 0),
        "advertisers": advertisers,
    }


def _sanitize_report_config(data):
    if not isinstance(data, dict):
        return data
    out = dict(data)
    customers = []
    for c in (data.get("serviceNaverCustomers") or []):
        if not isinstance(c, dict):
            continue
        nested = c.get("serviceNaverCustomer")
        cid = nested.get("id") if isinstance(nested, dict) else c.get("serviceNaverCustomerId")
        customers.append(
            {
                "service_naver_customer_id": cid,
                "bizmoneyOrder": c.get("bizmoneyOrder"),
                "exhaustOrder": c.get("exhaustOrder"),
            }
        )
    out["serviceNaverCustomers"] = customers
    return out


def _get_report_config(service_id: int, report_id: int) -> dict:
    try:
        data = _get_client().get_report(service_id, report_id)
    except DdalkkakError as err:
        return _error_payload(service_id, err)
    return {"status": "success", "service_id": service_id, "report_config": _sanitize_report_config(data)}


def _get_campaign_stats(service_id, service_naver_customer_ids, start_at=None, end_at=None, metrics=None) -> dict:
    if not service_naver_customer_ids:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "invalid_input",
            "message": "service_naver_customer_ids가 비어있습니다",
        }
    if bool(start_at) != bool(end_at):
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "invalid_input",
            "message": "start_at과 end_at은 함께 지정해야 합니다",
        }
    if not start_at or not end_at:
        week_start, week_end = last_week_range_kst()
        start_at = start_at or week_start
        end_at = end_at or week_end
    resolved, invalid = _resolve_metrics(metrics)
    if invalid:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "invalid_input",
            "message": f"지원하지 않는 지표: {invalid} (허용: {sorted(ALLOWED_METRICS)})",
        }
    payload = {
        "serviceNaverCustomers": [
            {"serviceNaverCustomerId": cid, "bizmoney": True, "exhaust": True}
            for cid in service_naver_customer_ids
        ],
        "startAt": start_at,
        "endAt": end_at,
        "daily": True,
    }
    for metric in resolved:
        payload[metric] = True
    try:
        rows = _get_client().search_report(service_id, payload)
    except DdalkkakError as err:
        return _error_payload(service_id, err)
    if not isinstance(rows, list):
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "unexpected_response",
            "message": "통계 응답이 리스트 형식이 아닙니다",
        }
    period = {"start": start_at, "end": end_at}
    if not rows:
        return {
            "status": "no_data",
            "service_id": service_id,
            "period": period,
            "message": "해당 기간 통계가 없습니다",
        }
    return {"status": "success", "service_id": service_id, "period": period, "rows": rows}


def _safe_div(num, den):
    if not den:
        return None
    return num / den


def _round2(v):
    return round(v, 2) if isinstance(v, (int, float)) else None


def _sum_week(rows) -> dict:
    totals = {k: 0 for k in SUM_KEYS}
    for row in rows:
        for k in SUM_KEYS:
            v = row.get(k)
            if isinstance(v, (int, float)):
                totals[k] += v
    return totals


def _derive(totals: dict) -> dict:
    imp, clk, cost = totals["impCnt"], totals["clkCnt"], totals["totalAmt"]
    conv, rev = totals["ccnt"], totals["convAmt"]
    cpc = _safe_div(cost, clk)
    cpa = _safe_div(cost, conv)
    ctr = _safe_div(clk, imp)
    cvr = _safe_div(conv, clk)
    roas = _safe_div(rev, cost)
    return {
        "ctr": _round2(ctr * 100) if ctr is not None else None,
        "cpc": round(cpc) if cpc is not None else None,
        "cvr": _round2(cvr * 100) if cvr is not None else None,
        "roas": _round2(roas * 100) if roas is not None else None,
        "cpa": round(cpa) if cpa is not None else None,
    }


def _weekday_kr(date_str):
    try:
        d = datetime.strptime((date_str or "")[:10], "%Y-%m-%d")
        return WEEKDAY_KR[d.weekday()]
    except (ValueError, TypeError):
        return None


def _daily_rows(rows) -> list:
    out = []
    for row in rows:
        date_str = row.get("daily") or ""
        out.append(
            {
                "date": date_str,
                "weekday": _weekday_kr(date_str),
                "impCnt": row.get("impCnt"),
                "clkCnt": row.get("clkCnt"),
                "ctr": _round2(row.get("ctr")),
                "cpc": row.get("cpc"),
                "totalAmt": row.get("totalAmt"),
                "ccnt": row.get("ccnt"),
                "convAmt": row.get("convAmt"),
                "ror": _round2(row.get("ror")),
            }
        )
    return out


def _flag_anomalies(daily: list, derived: dict) -> list:
    flags = []
    refs = [("cpc", derived.get("cpc"), "CPC"), ("ctr", derived.get("ctr"), "CTR")]
    for d in daily:
        for key, wk_avg, label in refs:
            val = d.get(key)
            if val is None or not wk_avg:
                continue
            change = (val - wk_avg) / wk_avg * 100
            if abs(change) >= ANOMALY_THRESHOLD_PCT:
                flags.append(
                    {
                        "date": d["date"],
                        "weekday": d["weekday"],
                        "metric": label,
                        "value": val,
                        "week_avg": wk_avg,
                        "deviation_pct": _round2(change),
                    }
                )
    return flags


def _wow_change(cur: dict, prev: dict) -> dict:
    out = {}
    for key, cur_v in cur.items():
        prev_v = prev.get(key)
        if not isinstance(cur_v, (int, float)) or not isinstance(prev_v, (int, float)) or prev_v == 0:
            out[key] = None
        else:
            out[key] = _round2((cur_v - prev_v) / prev_v * 100)
    return out


def _week_stats(service_id, ncids, weeks_ago):
    start, end = _week_range_kst(weeks_ago)
    result = _get_campaign_stats(service_id, ncids, start, end, WEEKLY_METRICS)
    if result.get("status") == "success":
        sd, ed = start[:10], end[:10]
        rows = [r for r in result["rows"] if isinstance(r, dict) and sd <= (r.get("daily") or "")[:10] <= ed]
        if not rows:
            return start, end, {
                "status": "no_data",
                "service_id": service_id,
                "message": "요청 기간 내 통계가 없습니다",
            }
        result = {**result, "rows": rows}
    return start, end, result


def _weekly_metrics(service_id, ncids, last_weeks_ago=1, prev_weeks_ago=2) -> dict:
    if not ncids:
        return {
            "status": "error",
            "service_id": service_id,
            "error_type": "invalid_input",
            "message": "service_naver_customer_ids가 비어있습니다",
        }

    lw_start, lw_end, lw = _week_stats(service_id, ncids, last_weeks_ago)
    if lw["status"] == "error":
        return {**lw, "stage": "last_week"}
    if lw["status"] == "no_data":
        return {
            "status": "no_data",
            "service_id": service_id,
            "period": {"last_week": {"start": lw_start[:10], "end": lw_end[:10]}},
            "message": "지난주 통계가 없습니다",
        }

    lw_totals = _sum_week(lw["rows"])
    lw_derived = _derive(lw_totals)
    lw_daily = _daily_rows(lw["rows"])
    anomalies = _flag_anomalies(lw_daily, lw_derived)

    pw_start, pw_end, pw = _week_stats(service_id, ncids, prev_weeks_ago)
    prev_block = None
    caveat = None
    wow = None
    if pw["status"] == "success":
        pw_totals = _sum_week(pw["rows"])
        pw_derived = _derive(pw_totals)
        prev_block = {"totals": pw_totals, "derived": pw_derived}
        wow = _wow_change({**lw_totals, **lw_derived}, {**pw_totals, **pw_derived})
    elif pw["status"] == "no_data":
        caveat = "전전주 데이터 없음 → 전주 대비 불가, 지난주 단독 분석"
    else:
        caveat = f"전전주 조회 실패({pw.get('error_type')}) → 전주 대비 생략"

    return {
        "status": "success",
        "service_id": service_id,
        "period": {
            "last_week": {"start": lw_start[:10], "end": lw_end[:10]},
            "prev_week": {"start": pw_start[:10], "end": pw_end[:10]},
        },
        "last_week": {"totals": lw_totals, "derived": lw_derived, "daily": lw_daily},
        "prev_week": prev_block,
        "wow_change_pct": wow,
        "anomaly_flags": anomalies,
        "data_caveat": caveat,
    }


@tool
def list_advertisers(page: int = 0, size: int = 100) -> dict:
    """PoC 계정이 접근 가능한 광고주(서비스)와 각 서비스의 네이버 계정 목록을 조회한다.

    Args:
        page: 0부터 시작하는 페이지 번호
        size: 페이지당 항목 수
    """
    return _list_advertisers(page, size)


@tool
def get_report_config(service_id: int, report_id: int) -> dict:
    """광고주의 저장된 리포트 설정(지표·표시순서·집계기간)을 조회한다.

    Args:
        service_id: 광고주(서비스) 식별자
        report_id: 리포트 설정 식별자
    """
    return _get_report_config(service_id, report_id)


@tool
def get_campaign_stats(
    service_id: int,
    service_naver_customer_ids: list[int],
    start_at: str | None = None,
    end_at: str | None = None,
    metrics: list[str] | None = None,
) -> dict:
    """광고주의 네이버 검색광고 통계를 일별로 라이브 조회한다.

    Args:
        service_id: 광고주(서비스) 식별자
        service_naver_customer_ids: list_advertisers가 돌려준 service_naver_customer_id(네이버 계정 내부 PK) 목록
        start_at: 조회 시작 ISO datetime(예 2026-06-15T00:00:00+09:00). 생략 시 지난주 월요일
        end_at: 조회 종료 ISO datetime(예 2026-06-21T23:59:59+09:00). 생략 시 지난주 일요일
        metrics: 포함할 지표 목록(impCnt, clkCnt, ctr, cpc, totalAmt, convAmt, ror 등). 생략 시 기본 지표. 허용 외 지표가 있으면 invalid_input 오류
    """
    return _get_campaign_stats(service_id, service_naver_customer_ids, start_at, end_at, metrics)
