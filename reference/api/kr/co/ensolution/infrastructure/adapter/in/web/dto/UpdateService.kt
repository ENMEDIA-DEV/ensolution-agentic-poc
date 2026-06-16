package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.LogoSize
import kr.co.ensolution.domain.enum.ServiceType

@Schema(description = "서비스 수정 DTO")
data class UpdateService(
    @Schema(description = "유형")
    val type: ServiceType? = null,
    @Schema(description = "이름")
    val name: String? = null,
    @Schema(description = "키워드 순위 접미사 표시 여부")
    val isShowKeywordRankPrefix: Boolean? = null,
    @Schema(description = "가격 표시 원 접미사 표시 여부")
    val isShowWonPrefix: Boolean? = null,
    @Schema(description = "로고 노출 여부")
    val isShowLogo: Boolean? = null,
    @Schema(description = "로고 크기")
    val logoSize: LogoSize? = null,
    @Schema(description = "자동 차단 사용 여부")
    val isAutoIpBlock: Boolean? = null,
    @Schema(description = "자동 차단 기간")
    val autoIpBlockPeriod: Long? = null,
    @Schema(description = "자동 차단 유효 광고 수")
    val autoIpBlockAdValidCount: Long? = null,
    @Schema(description = "자동 차단 광고 수")
    val autoIpBlockAdCount: Long? = null,
    @Schema(description = "체류 시간 자동 차단 사용 여부")
    val isActiveAutoIpBlockStayTime: Boolean? = null,
    @Schema(description = "자동 차단 체류 시간")
    val autoIpBlockStayTime: Long? = null,
    @Schema(description = "자동 차단 체류 시간 개수")
    val autoIpBlockStayTimeCount: Long? = null,
    @Schema(description = "순서")
    val sortOrder: Long? = null,
    @Schema(description = "서비스 방문자 차단 팝업 안내")
    val serviceIpBlockPopupInfo: UpdateServiceIpBlockPopup? = null,
    @Schema(description = "서비스 방문자 차단 팝업 경고")
    val serviceIpBlockPopupWarning: UpdateServiceIpBlockPopup? = null,
    @Schema(description = "서비스 방문자 차단 팝업 차단")
    val serviceIpBlockPopupBlock: UpdateServiceIpBlockPopup? = null,
)
