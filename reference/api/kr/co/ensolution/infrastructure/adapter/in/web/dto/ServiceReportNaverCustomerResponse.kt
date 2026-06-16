package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class ServiceReportNaverCustomerResponse(
    val id: Long,
    val serviceNaverCustomer: ServiceNaverCustomerSimpleResponse,
    val bizmoneyOrder: Long? = null,
    val exhaustOrder: Long? = null,
)
