package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class ServiceReportSearchServiceNaverCustomerRequest(
    val serviceNaverCustomerId: Long,
    val bizmoney: Boolean? = null,
    val exhaust: Boolean? = null,
)
