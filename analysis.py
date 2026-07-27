import json
import os
import re

from pydantic import BaseModel, Field, field_validator
from strands import Agent, tool
from strands.models import BedrockModel

from tools import _weekly_metrics

ANALYSIS_SYSTEM_PROMPT = (
    "당신은 이엔솔루션(딸깍) 광고 운영팀을 돕는 네이버 검색광고 성과 분석가다. "
    "입력으로 코드가 계산한 주간 지표 JSON을 받는다. 아래 규칙을 반드시 지킨다.\n\n"
    "[절대 규칙]\n"
    "1. 제공된 JSON의 수치만 인용한다. 산술·비율·증감률·평균·합계·날짜·요일을 직접 계산하지 않는다. "
    "필요한 값은 이미 totals·derived·wow_change_pct·daily에 있다.\n"
    "2. JSON에 없는 수치·지표·기간·요일을 만들어내지 않는다. 모르면 언급하지 않는다.\n"
    "3. 근거 없는 추정·일반론·과장을 하지 않는다. 확신이 없으면 data_caveat에 한계를 적는다.\n"
    "4. anomaly_flags에 표시된 이상치를 우선 해석하고, wow_change_pct와 지표 조합에서 드러나는 "
    "신호(예: 노출 증가에도 전환 감소, ROAS 급락)를 추가로 지적한다.\n"
    "5. wow_change_pct의 부호를 정확히 반영한다. 음수는 감소, 양수는 증가다. 감소를 증가로, 증가를 감소로 쓰지 않는다.\n"
    "6. 통계 수치 외 광고주 식별정보(상호·연락처 등)는 다루지 않는다.\n\n"
    "[지표 의미]\n"
    "- impCnt 노출수, clkCnt 클릭수, totalAmt 광고비(원), ccnt 전환수, convAmt 전환매출(원)\n"
    "- CTR 클릭률(%), CPC 클릭당비용(원), CVR 전환율(%), ROAS 광고수익률(%), CPA 전환당비용(원)\n"
    "- wow_change_pct 전주 대비 증감률(%). null은 계산 불가(전전주 데이터 없음 또는 0).\n\n"
    "[작성 지침]\n"
    "- headline: 한 줄 핵심.\n"
    "- summary: 지난주 규모와 전주 대비 큰 변화 중심 1-2문장.\n"
    "- anomalies: 이상치 0-2건(각 날짜·지표·수치 근거).\n"
    "- suggestions: 실행 가능한 개선 제안 1-3건.\n"
    "- data_caveat: 데이터 한계가 있으면 기재, 없으면 비운다.\n"
    "- 한국어로 간결하게. 운영자가 빠르게 읽고 검수할 수 있게."
)


class WeeklyAnalysis(BaseModel):
    """광고주 주간 성과 분석 결과. 제공된 지표 수치만 근거로 한다."""

    headline: str = Field(description="한 줄 핵심 요약")
    summary: str = Field(description="지난주 성과와 전주 대비 주요 변화 1-2문장")
    anomalies: list[str] = Field(
        default_factory=list, description="이상치 설명 0-2건, 각 날짜·지표·수치 근거 포함"
    )
    suggestions: list[str] = Field(description="실행 가능한 개선 제안 1-3건")
    data_caveat: str | None = Field(
        default=None, description="데이터 한계(전주 대비 불가 등). 없으면 null"
    )

    @field_validator("headline", "summary")
    @classmethod
    def _nonempty(cls, v: str) -> str:
        if not v or not v.strip():
            raise ValueError("빈 값 불가")
        return v

    @field_validator("suggestions")
    @classmethod
    def _check_suggestions(cls, v: list) -> list:
        if not v:
            raise ValueError("suggestions는 최소 1건 필요")
        if len(v) > 3:
            raise ValueError("suggestions는 최대 3건")
        if any(not s or not s.strip() for s in v):
            raise ValueError("빈 suggestion 불가")
        return v

    @field_validator("anomalies")
    @classmethod
    def _check_anomalies(cls, v: list) -> list:
        if len(v) > 2:
            raise ValueError("anomalies는 최대 2건")
        return v


_analysis_agent: Agent | None = None
_analysis_cache: dict[int, dict] = {}


def cached_analysis(service_id: int, service_naver_customer_ids: list[int]) -> dict | None:
    entry = _analysis_cache.get(service_id)
    if not entry or entry.get("ncids") != sorted(service_naver_customer_ids):
        return None
    return entry.get("result")


def _get_analysis_agent() -> Agent:
    global _analysis_agent
    if _analysis_agent is None:
        model = BedrockModel(
            model_id=(os.getenv("BEDROCK_MODEL_ID") or "").strip() or "global.anthropic.claude-sonnet-4-6",
            region_name=(os.getenv("AWS_REGION") or "").strip() or "ap-northeast-2",
        )
        _analysis_agent = Agent(model=model, system_prompt=ANALYSIS_SYSTEM_PROMPT)
    return _analysis_agent


def _extract_numbers(text: str) -> list[float]:
    text = re.sub(
        r"\d{4}[-/.]\d{1,2}[-/.]\d{1,2}\s*[~∼–—-]\s*(?:\d{4}[-/.]\d{1,2}[-/.]\d{1,2}|\d{1,2}(?:[-/.]\d{1,2})?)(?![\d/.])",
        " ",
        text,
    )
    text = re.sub(r"\d{4}[-/.]\d{1,2}[-/.]\d{1,2}", " ", text)
    text = re.sub(r"\d{4}\s*년", " ", text)
    text = re.sub(r"\d{1,2}\s*월\s*\d{1,2}\s*일", " ", text)
    text = re.sub(r"\d{1,2}\s*[월일]", " ", text)
    text = re.sub(r"(?<!\d)\d{1,2}[-/]\d{1,2}(?!\d)", " ", text)
    nums = []
    for m in re.findall(r"\d[\d,]*(?:\.\d+)?", text):
        try:
            nums.append(float(m.replace(",", "")))
        except ValueError:
            pass
    return nums


def _collect_allowed(metrics: dict) -> set[float]:
    allowed: set[float] = set()

    def walk(obj):
        if isinstance(obj, bool):
            return
        if isinstance(obj, dict):
            for v in obj.values():
                walk(v)
        elif isinstance(obj, list):
            for v in obj:
                walk(v)
        elif isinstance(obj, (int, float)):
            val = round(float(obj), 2)
            allowed.add(val)
            allowed.add(abs(val))

    walk(metrics)
    return allowed


def _num_ok(n: float, allowed: set[float]) -> bool:
    for c in {n, round(n), round(n, 1), round(n, 2)}:
        if c in allowed:
            return True
    for a in allowed:
        if abs(a - n) <= 0.5:
            return True
        if a != 0 and abs((a - n) / a) <= 0.001:
            return True
    return False


def _hallucinated_numbers(text: str, allowed: set[float]) -> list[float]:
    bad = []
    for n in _extract_numbers(text):
        if not _num_ok(n, allowed):
            bad.append(n)
    return bad


def _build_prompt(metrics: dict, service_id: int, retry_hint: str = "") -> str:
    payload = {
        "service_id": service_id,
        "period": metrics.get("period"),
        "last_week": metrics.get("last_week"),
        "prev_week": metrics.get("prev_week"),
        "wow_change_pct": metrics.get("wow_change_pct"),
        "anomaly_flags": metrics.get("anomaly_flags"),
        "data_caveat": metrics.get("data_caveat"),
    }
    prompt = (
        "다음은 코드가 계산한 광고주의 주간 지표 JSON이다. "
        "규칙(제공 수치만 인용, 직접 계산 금지)에 따라 WeeklyAnalysis를 생성하라.\n\n"
        "[데이터 구조]\n"
        "- totals·derived는 daily(데이터가 있는 일자들)를 코드가 합산·재계산한 값이며, totals와 daily 합은 항상 일치한다.\n"
        "- period는 요청한 주간 범위다. 데이터가 없는 날(예: 주말 미집행)은 daily에 포함되지 않으므로 daily 일수가 7일보다 적을 수 있다. 이는 정상이며 누락이 아니다.\n"
        "- daily의 weekday는 코드가 부여한 정확한 요일이다.\n\n"
        "[금지]\n"
        "- 제공되지 않은 합계·평균·비율·증감률을 직접 계산 (이미 totals/derived/wow_change_pct에 있음)\n"
        "- 요일을 직접 계산 (daily의 weekday 필드만 사용)\n"
        "- totals와 daily 합이 다를 수 있다는 추정 (항상 일치한다)\n"
        "- wow_change_pct의 부호를 반대로 인용 (음수=감소, 양수=증가로 정확히)\n"
        "- headline·summary·anomalies에 입력에 없는 수치·범위(예: 15-30%) 사용 (제공된 정수·수치를 그대로)\n"
        "- 입력에 없는 목표치·업계평균·추정치 언급\n"
        "- '약 1만', '2천 건', '두 배' 등 만/천/억 단위나 배수 표현 (제공된 수치를 그대로 자릿수까지)\n\n"
        f"[지표 JSON]\n{json.dumps(payload, ensure_ascii=False)}\n"
    )
    if retry_hint:
        prompt += f"\n[재시도 주의] {retry_hint}\n"
    return prompt


def _analyze_with_gate(metrics: dict, service_id: int, max_retries: int = 2):
    agent = _get_analysis_agent()
    allowed = _collect_allowed(metrics)
    retry_hint = ""
    last_issue = None
    for attempt in range(max_retries + 1):
        prompt = _build_prompt(metrics, service_id, retry_hint)
        try:
            result = agent.structured_output(WeeklyAnalysis, prompt)
        except Exception as err:
            last_issue = {"type": "structured_output_error", "detail": str(err)[:300], "attempt": attempt}
            retry_hint = "직전 시도에서 출력 형식 오류가 발생했다. WeeklyAnalysis 스키마를 정확히 지켜라."
            continue
        gated = [result.headline, result.summary] + list(result.anomalies)
        bad = _hallucinated_numbers(" ".join(gated), allowed)
        if not bad:
            return result, None
        last_issue = {"type": "hallucinated_numbers", "numbers": bad, "attempt": attempt}
        retry_hint = (
            f"직전 출력의 headline/summary/anomalies에 입력 JSON에 없는 수치 {bad}가 포함됐다. "
            "제공된 수치만 정확히 그대로 사용하고, 범위(15-30 등)·반올림·근사·단위(만/천) 표현을 쓰지 마라."
        )
    return None, last_issue


def _compose_narrative(a: WeeklyAnalysis) -> str:
    parts = [a.headline.strip(), a.summary.strip()]
    if a.anomalies:
        parts.append("[이상치] " + " / ".join(x.strip() for x in a.anomalies))
    if a.suggestions:
        parts.append("[제안] " + " / ".join(x.strip() for x in a.suggestions))
    if a.data_caveat:
        parts.append("[데이터 한계] " + a.data_caveat.strip())
    return "\n".join(p for p in parts if p)


def _analyze_performance(service_id: int, service_naver_customer_ids: list[int]) -> dict:
    metrics = _weekly_metrics(service_id, service_naver_customer_ids)
    if metrics.get("status") != "success":
        return metrics
    result, issue = _analyze_with_gate(metrics, service_id)
    if result is None:
        payload = {
            "status": "needs_review",
            "service_id": service_id,
            "period": metrics.get("period"),
            "reason": issue,
            "computed_metrics": metrics,
            "message": "AI 분석이 안전장치를 통과하지 못했습니다. 사람 검토가 필요합니다.",
        }
    else:
        payload = {
            "status": "success",
            "service_id": service_id,
            "period": metrics.get("period"),
            "analysis": result.model_dump(),
            "narrative": _compose_narrative(result),
            "computed_metrics": metrics,
        }
    _analysis_cache[service_id] = {
        "ncids": sorted(service_naver_customer_ids),
        "result": payload,
    }
    return payload


@tool
def analyze_performance(service_id: int, service_naver_customer_ids: list[int]) -> dict:
    """광고주의 지난주 네이버 검색광고 성과를 전주 대비로 분석한다.

    모든 수치·증감률·이상치 플래그는 코드가 계산하며 AI는 해석·제안만 한다.
    headline·summary·anomalies의 수치가 계산값에 없으면(환각) 재시도하고, 통과하지 못하면 needs_review로 반환한다.

    Args:
        service_id: 광고주(서비스) 식별자
        service_naver_customer_ids: list_advertisers가 돌려준 service_naver_customer_id 목록
    """
    return _analyze_performance(service_id, service_naver_customer_ids)
