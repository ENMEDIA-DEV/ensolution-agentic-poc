package kr.co.ensolution.application.query

data class ServiceReportSearchServiceNaverCustomerQuery(
    val serviceNaverCustomerId: Long,
    val bizmoney: Boolean? = null,
    val exhaust: Boolean? = null,
)
