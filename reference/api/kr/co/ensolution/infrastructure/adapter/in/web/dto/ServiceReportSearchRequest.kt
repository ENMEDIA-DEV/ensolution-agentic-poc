package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import java.time.OffsetDateTime

data class ServiceReportSearchRequest(
    val serviceNaverCustomers: List<ServiceReportSearchServiceNaverCustomerRequest>? = null,
    val startAt: OffsetDateTime,
    val endAt: OffsetDateTime,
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
