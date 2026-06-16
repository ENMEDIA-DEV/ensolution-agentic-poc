package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.ServiceReport
import kr.co.ensolution.domain.model.ServiceReportNaverCustomer
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportDetailResponse
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.ServiceReportResponse

fun ServiceReport.toResponse() =
    ServiceReportResponse(
        id = requireNotNull(id),
        name = name,
        isAutoStatistical = isAutoStatistical,
        autoStatisticalBaseAt = autoStatisticalBaseAt,
        isShowDashboard = isShowDashboard,
        statisticalPeriodType = statisticalPeriodType,
        statisticalPeriod = statisticalPeriod,
        statisticalPeriodTimeHour = statisticalPeriodTimeHour,
        statisticalPeriodTimeMinute = statisticalPeriodTimeMinute,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )

fun ServiceReport.toDetailResponse(serviceNaverCustomers: Set<ServiceReportNaverCustomer>) =
    ServiceReportDetailResponse(
        id = requireNotNull(id),
        serviceNaverCustomers = serviceNaverCustomers.map { it.toResponse() },
        template = template,
        name = name,
        isAutoStatistical = isAutoStatistical,
        autoStatisticalBaseAt = autoStatisticalBaseAt,
        isShowDashboard = isShowDashboard,
        statisticalPeriodType = statisticalPeriodType,
        statisticalPeriod = statisticalPeriod,
        statisticalPeriodTimeHour = statisticalPeriodTimeHour,
        statisticalPeriodTimeMinute = statisticalPeriodTimeMinute,
        impCntOrder = impCntOrder,
        clkCntOrder = clkCntOrder,
        ctrOrder = ctrOrder,
        cpcOrder = cpcOrder,
        totalAmtOrder = totalAmtOrder,
        avgRnkOrder = avgRnkOrder,
        viewCntOrder = viewCntOrder,
        ccntOrder = ccntOrder,
        crtoOrder = crtoOrder,
        convAmtOrder = convAmtOrder,
        rorOrder = rorOrder,
        cpConvOrder = cpConvOrder,
        dailyOrder = dailyOrder,
        weeklyOrder = weeklyOrder,
        dayOrder = dayOrder,
        hourOrder = hourOrder,
        monthlyOrder = monthlyOrder,
        quarterlyOrder = quarterlyOrder,
        createdAt = createdAt,
        updatedAt = updatedAt,
    )
