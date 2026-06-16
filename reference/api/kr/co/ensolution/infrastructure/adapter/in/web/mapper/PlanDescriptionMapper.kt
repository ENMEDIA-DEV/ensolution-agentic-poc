package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.PlanDescription
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PlanDescriptionSimpleResponse

fun PlanDescription.toSimpleResponse() =
    PlanDescriptionSimpleResponse(
        id = requireNotNull(id),
        title = title,
        createdByUser = requireNotNull(createdByUser).toSimpleResponse(),
        updatedByUser = requireNotNull(updatedByUser).toSimpleResponse(),
        createdAt = createdAt,
        updatedAt = updatedAt,
        sortOrder = sortOrder,
    )
