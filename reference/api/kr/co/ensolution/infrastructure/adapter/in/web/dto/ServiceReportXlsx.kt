package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import java.time.LocalDate

data class ServiceReportXlsx(
    val serviceNaverCustomers: List<ServiceReportServiceNaverCustomerXlsx>,
    val startAt: LocalDate,
    val endAt: LocalDate,
    val name: String,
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
)
