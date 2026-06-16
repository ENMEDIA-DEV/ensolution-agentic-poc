package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateServiceReportCommand
import kr.co.ensolution.domain.model.ServiceReportWithServiceReportNaverCustomers

interface UpdateServiceReportUseCase {
    fun updateServiceReport(
        serviceId: Long,
        id: Long,
        command: UpdateServiceReportCommand,
    ): ServiceReportWithServiceReportNaverCustomers
}
