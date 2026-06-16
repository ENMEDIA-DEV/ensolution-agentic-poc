package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.ServiceReportSearchServiceNaverCustomer
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchServiceNaverCustomerResponse

fun ServiceReportSearchServiceNaverCustomer.toResponse() =
    ServiceReportSearchServiceNaverCustomerResponse(
        id = id,
        bizmoney = bizmoney,
        exhaust = exhaust,
    )
