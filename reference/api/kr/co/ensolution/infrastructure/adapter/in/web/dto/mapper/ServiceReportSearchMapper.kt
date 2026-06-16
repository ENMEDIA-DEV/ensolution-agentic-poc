package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.ServiceReportSearch
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchResponse

fun ServiceReportSearch.toResponse() =
    ServiceReportSearchResponse(
        serviceNaverCustomers = serviceNaverCustomers?.map { it.toResponse() },
        impCnt = impCnt,
        clkCnt = clkCnt,
        ctr = ctr,
        cpc = cpc,
        totalAmt = totalAmt,
        avgRnk = avgRnk,
        viewCnt = viewCnt,
        ccnt = ccnt,
        crto = crto,
        convAmt = convAmt,
        cpConv = cpConv,
        ror = ror,
        daily = daily,
        weekly = weekly,
        day = day,
        hour = hour,
        monthly = monthly,
        quarterly = quarterly,
    )
