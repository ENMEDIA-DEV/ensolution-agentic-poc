package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.ServiceReportNaverCustomer
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportNaverCustomerResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper.toSimpleResponse

fun ServiceReportNaverCustomer.toResponse() =
    ServiceReportNaverCustomerResponse(
        id = requireNotNull(id),
        serviceNaverCustomer = serviceNaverCustomer.toSimpleResponse(),
        bizmoneyOrder = bizmoneyOrder,
        exhaustOrder = exhaustOrder,
    )
