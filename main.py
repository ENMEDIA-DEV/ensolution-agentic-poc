import os

from bedrock_agentcore import BedrockAgentCoreApp
from strands import Agent
from strands.models import BedrockModel
from strands.tools.executors import SequentialToolExecutor

from analysis import analyze_performance
from report import compose_review, generate_xlsx_report
from tools import get_campaign_stats, get_report_config, list_advertisers

app = BedrockAgentCoreApp()

model = BedrockModel(
    model_id=(os.getenv("BEDROCK_MODEL_ID") or "").strip() or "global.anthropic.claude-sonnet-4-6",
    region_name=(os.getenv("AWS_REGION") or "").strip() or "ap-northeast-2",
)

SYSTEM_PROMPT = (
    "당신은 이엔솔루션(딸깍) 광고 운영팀을 돕는 분석 어시스턴트다. "
    "광고주 성과 분석·리포트 요청에는 analyze_performance 도구를 사용한다. 이 도구는 코드가 계산한 지표와 "
    "안전장치를 통과한 AI 분석(narrative·analysis)을 반환한다. "
    "도구가 제공한 수치를 그대로 인용하라. 합계·평균·비율·증감률 등 어떤 값도 직접 계산하거나 새로 만들지 마라. "
    "computed_metrics를 표로 정리할 때도 그 안에 있는 값만 옮겨 적고, 없는 값은 만들지 마라. "
    "단순 통계 조회는 list_advertisers·get_campaign_stats를, 리포트 설정 조회는 get_report_config를 쓴다. "
    "주간 검수 패키지·엑셀 리포트 요청에는 compose_review를 사용한다. 이 도구는 분석·엑셀 생성을 내부에서 알아서 수행하고 "
    "검수 패키지를 S3에 저장한다. 엑셀만 필요하면 generate_xlsx_report를 쓴다. "
    "검수의 근거는 S3의 패키지이며, 너의 응답은 상태·패키지 위치·narrative 전달 중심의 참고용이다. "
    "패키지나 도구 반환값의 수치·내용을 재구성하거나 재계산하지 마라. "
    "도구가 status로 error·no_data·needs_review를 반환하면 수치를 추측하거나 0으로 채우지 말고 그 사유를 그대로 전달한다. "
    "needs_review는 분석이 안전장치를 통과하지 못한 상태이므로 수치를 단정하지 말고 사람 검토가 필요함을 알린다. "
    "통계 수치 외 광고주 식별정보는 다루지 않는다."
)

TOOLS = [
    list_advertisers,
    get_report_config,
    get_campaign_stats,
    analyze_performance,
    generate_xlsx_report,
    compose_review,
]


def _new_agent() -> Agent:
    return Agent(
        model=model,
        tools=TOOLS,
        system_prompt=SYSTEM_PROMPT,
        tool_executor=SequentialToolExecutor(),
    )


@app.entrypoint
def invoke(payload):
    if not isinstance(payload, dict):
        return {"error": "payload must be a JSON object"}
    prompt = payload.get("prompt")
    if not isinstance(prompt, str) or not prompt.strip():
        return {"error": "prompt is required"}
    agent = _new_agent()
    result = agent(prompt)
    return {"result": result.message}


if __name__ == "__main__":
    app.run()
