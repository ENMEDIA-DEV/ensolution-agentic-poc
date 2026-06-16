package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateService

fun UpdateService.toCommand() =
    UpdateServiceCommand(
        type = type,
        name = name,
        isShowKeywordRankPrefix = isShowKeywordRankPrefix,
        isShowWonPrefix = isShowWonPrefix,
        isShowLogo = isShowLogo,
        logoSize = logoSize,
        isAutoIpBlock = isAutoIpBlock,
        autoIpBlockPeriod = autoIpBlockPeriod,
        autoIpBlockAdValidCount = autoIpBlockAdValidCount,
        autoIpBlockAdCount = autoIpBlockAdCount,
        isActiveAutoIpBlockStayTime = isActiveAutoIpBlockStayTime,
        autoIpBlockStayTime = autoIpBlockStayTime,
        autoIpBlockStayTimeCount = autoIpBlockStayTimeCount,
        sortOrder = sortOrder,
        serviceIpBlockPopupInfo = serviceIpBlockPopupInfo?.toCommand(),
        serviceIpBlockPopupWarning = serviceIpBlockPopupWarning?.toCommand(),
        serviceIpBlockPopupBlock = serviceIpBlockPopupBlock?.toCommand(),
    )
