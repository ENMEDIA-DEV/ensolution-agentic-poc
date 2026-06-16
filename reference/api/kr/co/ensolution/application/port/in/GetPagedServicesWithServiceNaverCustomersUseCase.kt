package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.query.ServiceQuery
import kr.co.ensolution.domain.model.AuthenticatedUser
import kr.co.ensolution.domain.model.Page
import kr.co.ensolution.domain.model.Pageable
import kr.co.ensolution.domain.model.ServiceWithServiceNaverCustomers

interface GetPagedServicesWithServiceNaverCustomersUseCase {
    fun getPagedServicesWithServiceNaverCustomers(
        pageable: Pageable,
        query: ServiceQuery,
        authenticatedUser: AuthenticatedUser,
    ): Page<ServiceWithServiceNaverCustomers>
}
