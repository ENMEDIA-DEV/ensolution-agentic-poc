package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import kr.co.ensolution.domain.enum.ServiceReportStatisticalPeriodType
import java.time.LocalDate
import java.time.LocalDateTime

data class ServiceReportResponse(
    val id: Long,
    val name: String,
    val isAutoStatistical: Boolean,
    val autoStatisticalBaseAt: LocalDate,
    val isShowDashboard: Boolean,
    val statisticalPeriodType: ServiceReportStatisticalPeriodType,
    val statisticalPeriod: Long,
    val statisticalPeriodTimeHour: Long,
    val statisticalPeriodTimeMinute: Long,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)
