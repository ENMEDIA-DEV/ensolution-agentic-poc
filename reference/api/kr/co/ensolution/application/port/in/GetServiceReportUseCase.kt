package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.domain.model.ServiceReportWithServiceReportNaverCustomers

interface GetServiceReportUseCase {
    fun getServiceReport(
        serviceId: Long,
        id: Long,
    ): ServiceReportWithServiceReportNaverCustomers
}
