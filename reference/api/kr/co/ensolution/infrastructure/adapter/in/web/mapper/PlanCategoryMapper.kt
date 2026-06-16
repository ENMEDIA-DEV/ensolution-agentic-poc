package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.PlanCategory
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanCategoryDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanCategoryResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanCategorySimpleResponse

fun PlanCategory.toResponse() =
    PlanCategoryResponse(
        id = requireNotNull(id),
        name = name,
        createdByUser = requireNotNull(createdByUser).toSimpleResponse(),
        updatedByUser = requireNotNull(updatedByUser).toSimpleResponse(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        sortOrder = sortOrder,
    )

fun PlanCategory.toSimpleResponse() =
    PlanCategorySimpleResponse(
        id = requireNotNull(id),
        name = name,
    )

fun PlanCategory.toDetailResponse() =
    PlanCategoryDetailResponse(
        id = requireNotNull(id),
        name = name,
        createdByUser = requireNotNull(createdByUser).toSimpleResponse(),
        updatedByUser = requireNotNull(updatedByUser).toSimpleResponse(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        sortOrder = sortOrder,
    )
