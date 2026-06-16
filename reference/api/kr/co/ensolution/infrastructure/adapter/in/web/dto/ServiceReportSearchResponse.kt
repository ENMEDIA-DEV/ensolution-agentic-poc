package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import java.time.DayOfWeek
import java.time.LocalDate

data class ServiceReportSearchResponse(
    val serviceNaverCustomers: List<ServiceReportSearchServiceNaverCustomerResponse>? = null,
    val impCnt: Int? = null,
    val clkCnt: Int? = null,
    val ctr: Double? = null,
    val cpc: Int? = null,
    val totalAmt: Int? = null,
    val avgRnk: Double? = null,
    val viewCnt: Int? = null,
    val ccnt: Int? = null,
    val crto: Double? = null,
    val convAmt: Int? = null,
    val cpConv: Double? = null,
    val ror: Double? = null,
    val daily: LocalDate? = null,
    val weekly: LocalDate? = null,
    val day: DayOfWeek? = null,
    val hour: String? = null,
    val monthly: LocalDate? = null,
    val quarterly: LocalDate? = null,
)
