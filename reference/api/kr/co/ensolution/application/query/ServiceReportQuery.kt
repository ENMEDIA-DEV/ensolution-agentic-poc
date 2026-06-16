package kr.co.ensolution.application.query

import java.time.LocalDateTime

data class ServiceReportQuery(
    val ids: List<Long>? = null,
    val name: String? = null,
    val isShowDashboard: Boolean? = null,
    val createdStartAt: LocalDateTime? = null,
    val createdEndAt: LocalDateTime? = null,
    val updatedStartAt: LocalDateTime? = null,
    val updatedEndAt: LocalDateTime? = null,
)
