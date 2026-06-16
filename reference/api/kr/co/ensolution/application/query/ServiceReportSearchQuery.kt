package kr.co.ensolution.application.query

import java.time.LocalDate

data class ServiceReportSearchQuery(
    val serviceNaverCustomers: List<ServiceReportSearchServiceNaverCustomerQuery>? = null,
    val startAt: LocalDate,
    val endAt: LocalDate,
    val impCnt: Boolean? = null,
    val clkCnt: Boolean? = null,
    val ctr: Boolean? = null,
    val cpc: Boolean? = null,
    val totalAmt: Boolean? = null,
    val avgRnk: Boolean? = null,
    val viewCnt: Boolean? = null,
    val ccnt: Boolean? = null,
    val crto: Boolean? = null,
    val convAmt: Boolean? = null,
    val cpConv: Boolean? = null,
    val ror: Boolean? = null,
    val daily: Boolean? = null,
    val weekly: Boolean? = null,
    val day: Boolean? = null,
    val hour: Boolean? = null,
    val monthly: Boolean? = null,
    val quarterly: Boolean? = null,
)
