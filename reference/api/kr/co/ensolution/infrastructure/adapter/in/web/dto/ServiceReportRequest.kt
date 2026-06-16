package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import java.time.OffsetDateTime

data class ServiceReportRequest(
    val ids: List<Long>? = null,
    val name: String? = null,
    val isShowDashboard: Boolean? = null,
    val createdStartAt: OffsetDateTime? = null,
    val createdEndAt: OffsetDateTime? = null,
    val updatedStartAt: OffsetDateTime? = null,
    val updatedEndAt: OffsetDateTime? = null,
)
