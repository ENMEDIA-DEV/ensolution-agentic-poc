package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.Plan
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanSimpleResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toResponse

fun Plan.toResponse() =
    PlanResponse(
        id = requireNotNull(id),
        planCategory = planCategory.toSimpleResponse(),
        beforePrice = beforePrice,
        price = price,
        title = title,
        color = color,
        createdByUser = requireNotNull(createdByUser).toSimpleResponse(),
        updatedByUser = requireNotNull(updatedByUser).toSimpleResponse(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        sortOrder = sortOrder,
        isActive = isActive,
        planDescriptions = planDescriptions.map { it.toSimpleResponse() }.toSet(),
    )

fun Plan.toSimpleResponse() =
    PlanSimpleResponse(
        id = requireNotNull(id),
        planCategory = planCategory.toSimpleResponse(),
        title = title,
    )

fun Plan.toDetailResponse() =
    PlanDetailResponse(
        id = requireNotNull(id),
        planCategory = planCategory.toSimpleResponse(),
        beforePrice = beforePrice,
        price = price,
        title = title,
        color = color,
        pv = pv,
        monthlyMaxKeywordSearchCount = monthlyMaxKeywordSearchCount,
        monthlyMaxAutomaticBiddingCount = monthlyMaxAutomaticBiddingCount,
        maxKeywordTrackCount = maxKeywordTrackCount,
        maxReportCount = maxReportCount,
        maxKeywordReportCount = maxKeywordReportCount,
        maxNaverCustomerCount = maxNaverCustomerCount,
        maxGoogleAdsCount = maxGoogleAdsCount,
        maxKakaoBusinessCount = maxKakaoBusinessCount,
        maxServiceKakaoTalksCount = maxServiceKakaoTalksCount,
        maxServiceSmsesCount = maxServiceSmsesCount,
        createdByUser = requireNotNull(createdByUser).toSimpleResponse(),
        updatedByUser = requireNotNull(updatedByUser).toSimpleResponse(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        sortOrder = sortOrder,
        isActive = isActive,
        automaticBiddingConfig = automaticBiddingConfig.toResponse(),
        planDescriptions = planDescriptions.map { it.toSimpleResponse() }.toSet(),
    )
