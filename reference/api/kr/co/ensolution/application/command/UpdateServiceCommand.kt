package kr.co.ensolution.application.command

import kr.co.ensolution.domain.enum.LogoSize
import kr.co.ensolution.domain.enum.ServiceType

data class UpdateServiceCommand(
    val type: ServiceType? = null,
    val name: String? = null,
    val isShowKeywordRankPrefix: Boolean? = null,
    val isShowWonPrefix: Boolean? = null,
    val isShowLogo: Boolean? = null,
    val logoSize: LogoSize? = null,
    val isAutoIpBlock: Boolean? = null,
    val autoIpBlockPeriod: Long? = null,
    val autoIpBlockAdValidCount: Long? = null,
    val autoIpBlockAdCount: Long? = null,
    val isActiveAutoIpBlockStayTime: Boolean? = null,
    val autoIpBlockStayTime: Long? = null,
    val autoIpBlockStayTimeCount: Long? = null,
    val sortOrder: Long? = null,
    val serviceIpBlockPopupInfo: UpdateServiceIpBlockPopupCommand? = null,
    val serviceIpBlockPopupWarning: UpdateServiceIpBlockPopupCommand? = null,
    val serviceIpBlockPopupBlock: UpdateServiceIpBlockPopupCommand? = null,
)
