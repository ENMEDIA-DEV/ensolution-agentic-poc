package kr.co.ensolution.application.command

data class UpdateServiceReportServiceNaverCustomerCommand(
    val serviceNaverCustomerId: Long,
    val bizmoneyOrder: Long? = null,
    val exhaustOrder: Long? = null,
)
