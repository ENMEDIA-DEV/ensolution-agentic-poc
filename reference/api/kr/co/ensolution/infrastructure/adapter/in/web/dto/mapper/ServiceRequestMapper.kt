package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.query.ServiceQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceRequest

fun ServiceRequest.toQuery() =
    ServiceQuery(
        id = id,
        name = name,
        userId = userId,
        planId = planId,
        planCategoryId = planCategoryId,
    )
