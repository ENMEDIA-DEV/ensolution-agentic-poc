package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.Service
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceSimpleResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.mapper.toSimpleResponse

fun Service.toResponse() =
    ServiceResponse(
        id = requireNotNull(id),
        type = type,
        manager = manager?.toSimpleResponse(),
        user = user.toSimpleResponse(),
        plan = plan.toSimpleResponse(),
        isPlanCancel = isPlanCancel,
        planEndAt = planEndAt,
        name = name,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun Service.toSimpleResponse() =
    ServiceSimpleResponse(
        id = requireNotNull(id),
        type = type,
        user = user.toSimpleResponse(),
        manager = manager?.toSimpleResponse(),
        plan = plan.toSimpleResponse(),
        planEndAt = planEndAt,
        name = name,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun Service.toDetailResponse() =
    ServiceDetailResponse(
        id = requireNotNull(id),
        type = type,
        manager = manager?.toSimpleResponse(),
        user = user.toSimpleResponse(),
        plan = plan.toSimpleResponse(),
        isPlanCancel = isPlanCancel,
        planEndAt = planEndAt,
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
        createdAt = createdAt,
        updatedAt = updatedAt,
        terminateType = terminateType,
        serviceIpBlockPopupInfo = serviceIpBlockPopupInfo.toResponse(),
        serviceIpBlockPopupWarning = serviceIpBlockPopupWarning.toResponse(),
        serviceIpBlockPopupBlock = serviceIpBlockPopupBlock.toResponse(),
    )
