package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.query.ServiceReportSearchServiceNaverCustomerQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchServiceNaverCustomerRequest

fun ServiceReportSearchServiceNaverCustomerRequest.toQuery() =
    ServiceReportSearchServiceNaverCustomerQuery(
        serviceNaverCustomerId = serviceNaverCustomerId,
        bizmoney = bizmoney,
        exhaust = exhaust,
    )
