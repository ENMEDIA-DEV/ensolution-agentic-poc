package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.query.ServiceReportQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportRequest

fun ServiceReportRequest.toQuery() =
    ServiceReportQuery(
        ids = ids,
        name = name,
        isShowDashboard = isShowDashboard,
        createdStartAt = createdStartAt?.toLocalDateTime(),
        createdEndAt = createdEndAt?.toLocalDateTime(),
        updatedStartAt = updatedStartAt?.toLocalDateTime(),
        updatedEndAt = updatedEndAt?.toLocalDateTime(),
    )
