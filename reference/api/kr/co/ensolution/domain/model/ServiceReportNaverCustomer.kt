package kr.co.ensolution.domain.model

data class ServiceReportNaverCustomer(
    val id: Long? = null,
    val serviceReport: ServiceReport? = null,
    val serviceNaverCustomer: ServiceNaverCustomer,
    val bizmoneyOrder: Long? = null,
    val exhaustOrder: Long? = null,
)
