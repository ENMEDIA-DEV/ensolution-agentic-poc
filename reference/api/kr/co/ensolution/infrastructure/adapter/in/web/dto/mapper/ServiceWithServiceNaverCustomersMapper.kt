package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.ServiceWithServiceNaverCustomers
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceWithServiceNaverCustomersResponse

fun ServiceWithServiceNaverCustomers.toResponse() =
    ServiceWithServiceNaverCustomersResponse(
        service = service.toResponse(),
        serviceNaverCustomers = serviceNaverCustomers.map { it.toSimpleResponse() },
    )
