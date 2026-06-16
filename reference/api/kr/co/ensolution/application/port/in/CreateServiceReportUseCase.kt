package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.CreateServiceReportCommand
import kr.co.ensolution.domain.model.ServiceReportWithServiceReportNaverCustomers

interface CreateServiceReportUseCase {
    fun createServiceReport(
        serviceId: Long,
        command: CreateServiceReportCommand,
    ): ServiceReportWithServiceReportNaverCustomers
}
