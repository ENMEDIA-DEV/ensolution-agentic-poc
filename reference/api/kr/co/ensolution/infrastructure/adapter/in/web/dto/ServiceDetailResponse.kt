package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.LogoSize
import kr.co.ensolution.domain.enum.ServiceTerminateType
import kr.co.ensolution.domain.enum.ServiceType
import java.time.LocalDateTime

@Schema(description = "서비스 상세 응답 DTO")
data class ServiceDetailResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "유형")
    val type: ServiceType?,
    @Schema(description = "담당자")
    val manager: UserSimpleResponse?,
    @Schema(description = "사용자")
    val user: UserSimpleResponse,
    @Schema(description = "플랜")
    val plan: PlanSimpleResponse,
    @Schema(description = "플랜 취소 여부")
    val isPlanCancel: Boolean,
    @Schema(description = "플랜 종료일")
    val planEndAt: LocalDateTime,
    @Schema(description = "이름")
    val name: String,
    @Schema(description = "키워드 순위 접미사 표시 여부")
    val isShowKeywordRankPrefix: Boolean,
    @Schema(description = "가격 표시 원 접미사 표시 여부")
    val isShowWonPrefix: Boolean,
    @Schema(description = "로고 노출 여부")
    val isShowLogo: Boolean,
    @Schema(description = "로고 크기")
    val logoSize: LogoSize,
    @Schema(description = "자동 차단 사용 여부")
    val isAutoIpBlock: Boolean,
    @Schema(description = "자동 차단 기간")
    val autoIpBlockPeriod: Long = -1,
    @Schema(description = "자동 차단 유효 광고 수")
    val autoIpBlockAdValidCount: Long,
    @Schema(description = "자동 차단 광고 수")
    val autoIpBlockAdCount: Long,
    @Schema(description = "체류 시간 자동 차단 사용 여부")
    val isActiveAutoIpBlockStayTime: Boolean,
    @Schema(description = "자동 차단 체류 시간")
    val autoIpBlockStayTime: Long,
    @Schema(description = "자동 차단 체류 시간 개수")
    val autoIpBlockStayTimeCount: Long,
    @Schema(description = "순서")
    val sortOrder: Long?,
    @Schema(description = "생성일")
    val createdAt: LocalDateTime,
    @Schema(description = "수정일")
    val updatedAt: LocalDateTime,
    @Schema(description = "종료 유형")
    val terminateType: ServiceTerminateType?,
    @Schema(description = "서비스 방문자 차단 팝업 안내")
    val serviceIpBlockPopupInfo: ServiceIpBlockPopupResponse,
    @Schema(description = "서비스 방문자 차단 팝업 경고")
    val serviceIpBlockPopupWarning: ServiceIpBlockPopupResponse,
    @Schema(description = "서비스 방문자 차단 팝업 차단")
    val serviceIpBlockPopupBlock: ServiceIpBlockPopupResponse,
)
