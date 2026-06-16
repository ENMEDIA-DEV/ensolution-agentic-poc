package kr.co.ensolution.application.port.`in`

interface DeleteServiceReportUseCase {
    fun deleteServiceReport(
        serviceId: Long,
        id: Long,
    )
}
