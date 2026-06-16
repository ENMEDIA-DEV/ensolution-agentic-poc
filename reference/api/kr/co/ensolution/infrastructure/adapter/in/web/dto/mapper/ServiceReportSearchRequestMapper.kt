package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.query.ServiceReportSearchQuery
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportSearchRequest

fun ServiceReportSearchRequest.toQuery() =
    ServiceReportSearchQuery(
        serviceNaverCustomers = serviceNaverCustomers?.map { it.toQuery() },
        startAt = startAt.toLocalDate(),
        endAt = endAt.toLocalDate(),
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
