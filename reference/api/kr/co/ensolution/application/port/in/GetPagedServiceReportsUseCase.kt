package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.query.ServiceReportQuery
import kr.co.ensolution.domain.model.Page
import kr.co.ensolution.domain.model.Pageable
import kr.co.ensolution.domain.model.ServiceReport

interface GetPagedServiceReportsUseCase {
    fun getPagedServiceReports(
        serviceId: Long,
        pageable: Pageable,
        query: ServiceReportQuery,
    ): Page<ServiceReport>
}
