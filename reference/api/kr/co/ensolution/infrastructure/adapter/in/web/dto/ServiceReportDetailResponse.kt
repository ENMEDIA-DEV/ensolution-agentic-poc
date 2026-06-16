package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import kr.co.ensolution.domain.enum.ServiceReportStatisticalPeriodType
import kr.co.ensolution.domain.enum.ServiceReportTemplate
import java.time.LocalDate
import java.time.LocalDateTime

data class ServiceReportDetailResponse(
    val id: Long,
    val serviceNaverCustomers: List<ServiceReportNaverCustomerResponse>,
    val template: ServiceReportTemplate,
    val name: String,
    val isAutoStatistical: Boolean,
    val autoStatisticalBaseAt: LocalDate,
    val isShowDashboard: Boolean,
    val statisticalPeriodType: ServiceReportStatisticalPeriodType,
    val statisticalPeriod: Long,
    val statisticalPeriodTimeHour: Long,
    val statisticalPeriodTimeMinute: Long,
    val impCntOrder: Long? = null,
    val clkCntOrder: Long? = null,
    val ctrOrder: Long? = null,
    val cpcOrder: Long? = null,
    val totalAmtOrder: Long? = null,
    val avgRnkOrder: Long? = null,
    val viewCntOrder: Long? = null,
    val ccntOrder: Long? = null,
    val crtoOrder: Long? = null,
    val convAmtOrder: Long? = null,
    val rorOrder: Long? = null,
    val cpConvOrder: Long? = null,
    val dailyOrder: Long? = null,
    val weeklyOrder: Long? = null,
    val dayOrder: Long? = null,
    val hourOrder: Long? = null,
    val monthlyOrder: Long? = null,
    val quarterlyOrder: Long? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime,
)
