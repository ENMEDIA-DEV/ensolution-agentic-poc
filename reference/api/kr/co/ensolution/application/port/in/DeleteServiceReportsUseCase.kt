package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.query.ServiceReportQuery

interface DeleteServiceReportsUseCase {
    fun deleteServiceReports(
        serviceId: Long,
        query: ServiceReportQuery,
    )
}
