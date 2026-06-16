package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class CreateServiceReportNaverCustomer(
    val serviceNaverCustomerId: Long,
    val bizmoneyOrder: Long? = null,
    val exhaustOrder: Long? = null,
)
