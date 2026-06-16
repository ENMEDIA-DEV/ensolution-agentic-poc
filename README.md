# Agentic AI PoC — AWS Ad/Marketing AI Jumpstart

이엔미디어가 AWS Ad/Marketing AI Jumpstart 프로그램에 참여해, 사내 딸깍(이엔솔루션)
서비스에 Agentic AI 모듈을 도입하는 6주 PoC. 데모 개발·협업을 위한 저장소입니다.


## PoC 변경 이력

| 시점 | 내용 |
|---|---|
| 당초 제안 (설문 단계) | "다채널 광고 성과 통합 분석 + 자동 리포트 생성 Agent" 신규 프로젝트 |
| 변경 후 | 신규 프로젝트 폐기 → 기존 운영 중인 **딸깍(이엔솔루션) 서비스에 Agentic AI 모듈을 추가 도입**하는 방향으로 변경 |


## 합의된 방향

### 메인 시나리오 (A + B 결합)
- **A. 운영자 어시스턴트** — admin에 채팅 인터페이스를 추가. 운영자가 자연어로 광고주 성과·이상치·키워드 등을 질의, Agent가 매체·자체데이터 종합해 응답
- **B. 자동 주간 리포트** — 정기적으로 Agent가 광고주별 리포트 초안 생성, 운영자가 admin에서 검수 후 광고주에게 전달

### 기술 스택
- **기반 모델**: Amazon Bedrock (Claude 계열 우선 검토, 최종 선정은 PoC Week 1에 비교 검증)
- **Agent 프레임워크**: Strands Agents SDK (AWS 오픈소스, Python)
- **도구 연동 표준**: MCP (Model Context Protocol)

### PoC 범위
- 광고주 5개 표본
- 네이버 SA + 자체 트래픽 분석 중심
- Google Ads / Kakao 비즈니스 확장은 후속 과제


## 시스템 구조 (코드 검증 완료)

```
apps/ddalkkak/  (Next.js)         광고주가 보는 마케팅·결제 페이지
apps/admin/     (Next.js + MUI)   사내 운영팀이 다수 광고주를 관리하는 운영 어드민
                                  → Agent 모듈은 이 admin에 통합 예정
apps/api/       (Spring Boot)     공유 백엔드 (Hexagonal Architecture)
```

### 매체 연동 현황

| 매체 | 연동 수준 | 비고 |
|---|---|---|
| 네이버 검색광고 | 풀스택 | 캠페인·그룹·키워드·광고·통계·IP차단·리포트·스케줄러 |
| 네이버 플레이스 | 보조 | 키워드 모니터링용 |
| Google Ads (v41) | 기본 | OAuth + 계정/잔액/동기화 |
| Kakao 비즈니스 | 기본 | OAuth + 계정/잔액 + 카톡 알림 발송 |
| 자체 트래픽 분석 | 풍부 | 방문·전환·IP·인플로우·시간대별 |

### 이미 구현된 자동화 로직 (Agent의 Tool 후보)
- 자동입찰 엔진 (AutomaticBidding 도메인)
- 부정클릭 자동 차단 (AutoIpBlock + ServiceIpBlock)
- 키워드 모니터링 (ServiceKeywordTrack)
- 광고주 리포트 (ServiceReport)
- Redis Streams 이벤트 기반 비동기 처리


## 저장소 구조

```
reference/api/   딸깍 REST API 연동 계약 코드 (읽기 전용 발췌)
.env.example     환경 변수 템플릿
```

- `reference/api/` 는 에이전트가 호출하는 딸깍 API의 **계약 레이어**(컨트롤러·요청/응답
  DTO·도메인 모델·유스케이스 인터페이스)만 발췌한 것이다. 설정·DB·외부연동 구현은
  제외했다(아래 "민감정보 주의" 참조).
- Strands 에이전트(Python) 코드는 이 저장소에서 구현한다.


## 시작

```bash
cp .env.example .env   # 실제 값 입력 (커밋 금지)
```


## 민감정보 주의

자격증명·토큰·API 키·내부 주소는 `.env` 에만 두고 커밋하지 않는다(`.gitignore` 차단).
`reference/api/` 는 시크릿이 포함될 수 있는 설정·DB·외부연동 구현을 제외한 계약 레이어
발췌이며, 광고주 식별정보는 외부로 내보내지 않는다. LLM 입력은 식별정보 없는 통계
수치만 사용한다.
