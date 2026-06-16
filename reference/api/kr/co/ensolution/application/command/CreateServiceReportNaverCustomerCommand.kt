package kr.co.ensolution.application.command

data class CreateServiceReportNaverCustomerCommand(
    val serviceNaverCustomerId: Long,
    val bizmoneyOrder: Long? = null,
    val exhaustOrder: Long? = null,
)
