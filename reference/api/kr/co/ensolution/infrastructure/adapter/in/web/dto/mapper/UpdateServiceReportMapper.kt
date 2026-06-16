package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceReportCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceReport

fun UpdateServiceReport.toCommand() =
    UpdateServiceReportCommand(
        serviceNaverCustomers = serviceNaverCustomers.map { it.toCommand() },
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
    )
