package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.query.ServiceReportSearchQuery
import kr.co.ensolution.domain.model.ServiceReportSearch

interface GetServiceReportSearchUseCase {
    fun getServiceReportSearch(
        serviceId: Long,
        query: ServiceReportSearchQuery,
    ): List<ServiceReportSearch>
}
