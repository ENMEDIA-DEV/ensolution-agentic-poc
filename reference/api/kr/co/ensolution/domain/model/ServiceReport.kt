package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.ServiceReportStatisticalPeriodType
import kr.co.ensolution.domain.enum.ServiceReportStatisticalStatus
import kr.co.ensolution.domain.enum.ServiceReportTemplate
import java.time.LocalDate
import java.time.LocalDateTime

data class ServiceReport(
    val id: Long? = null,
    val service: Service,
    val template: ServiceReportTemplate,
    val name: String,
    val isShowDashboard: Boolean = false,
    val isAutoStatistical: Boolean = false,
    val autoStatisticalBaseAt: LocalDate,
    val statisticalPeriodType: ServiceReportStatisticalPeriodType,
    val statisticalPeriod: Long,
    val statisticalPeriodTimeHour: Long,
    val statisticalPeriodTimeMinute: Long,
    val statisticalStatus: ServiceReportStatisticalStatus,
    val impCntOrder: Long? = null,
    val clkCntOrder: Long? = null,
    val ctrOrder: Long? = null,
    val cpcOrder: Long? = null,
    val totalAmtOrder: Long? = null,
    val avgRnkOrder: Long? = null,
    val viewCntOrder: Long? = null,
    val ccntOrder: Long? = null,
    val crtoOrder: Long? = null,
    val convAmtOrder: Long? = null,
    val rorOrder: Long? = null,
    val cpConvOrder: Long? = null,
    val dailyOrder: Long? = null,
    val weeklyOrder: Long? = null,
    val dayOrder: Long? = null,
    val hourOrder: Long? = null,
    val monthlyOrder: Long? = null,
    val quarterlyOrder: Long? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
) {
    fun updateTemplate(template: ServiceReportTemplate) = copy(template = template)

    fun updateName(name: String) = copy(name = name)

    fun updateIsShowDashboard(isShowDashboard: Boolean = false) = copy(isShowDashboard = isShowDashboard)

    fun updateIsAutoStatistical(isAutoStatistical: Boolean = false) = copy(isAutoStatistical = isAutoStatistical)

    fun updateAutoStatisticalBaseAt(autoStatisticalBaseAt: LocalDate) = copy(autoStatisticalBaseAt = autoStatisticalBaseAt)

    fun updateStatisticalPeriodType(statisticalPeriodType: ServiceReportStatisticalPeriodType) =
        copy(statisticalPeriodType = statisticalPeriodType)

    fun updateStatisticalPeriod(statisticalPeriod: Long) = copy(statisticalPeriod = statisticalPeriod)

    fun updateStatisticalPeriodTimeHour(statisticalPeriodTimeHour: Long) = copy(statisticalPeriodTimeHour = statisticalPeriodTimeHour)

    fun updateStatisticalPeriodTimeMinute(statisticalPeriodTimeMinute: Long) =
        copy(statisticalPeriodTimeMinute = statisticalPeriodTimeMinute)

    fun updateStatisticalStatus(statisticalStatus: ServiceReportStatisticalStatus) = copy(statisticalStatus = statisticalStatus)

    fun updateImpCntOrder(impCntOrder: Long? = null) = copy(impCntOrder = impCntOrder)

    fun updateClkCntOrder(clkCntOrder: Long? = null) = copy(clkCntOrder = clkCntOrder)

    fun updateCtrOrder(ctrOrder: Long? = null) = copy(ctrOrder = ctrOrder)

    fun updateCpcOrder(cpcOrder: Long? = null) = copy(cpcOrder = cpcOrder)

    fun updateTotalAmtOrder(totalAmtOrder: Long? = null) = copy(totalAmtOrder = totalAmtOrder)

    fun updateAvgRnkOrder(avgRnkOrder: Long? = null) = copy(avgRnkOrder = avgRnkOrder)

    fun updateViewCntOrder(viewCntOrder: Long? = null) = copy(viewCntOrder = viewCntOrder)

    fun updateCcntOrder(ccntOrder: Long? = null) = copy(ccntOrder = ccntOrder)

    fun updateCrtoOrder(crtoOrder: Long? = null) = copy(crtoOrder = crtoOrder)

    fun updateConvAmtOrder(convAmtOrder: Long? = null) = copy(convAmtOrder = convAmtOrder)

    fun updateRorOrder(rorOrder: Long? = null) = copy(rorOrder = rorOrder)

    fun updateCpConvOrder(cpConvOrder: Long? = null) = copy(cpConvOrder = cpConvOrder)

    fun updateDailyOrder(dailyOrder: Long? = null) = copy(dailyOrder = dailyOrder)

    fun updateWeeklyOrder(weeklyOrder: Long? = null) = copy(weeklyOrder = weeklyOrder)

    fun updateDayOrder(dayOrder: Long? = null) = copy(dayOrder = dayOrder)

    fun updateHourOrder(hourOrder: Long? = null) = copy(hourOrder = hourOrder)

    fun updateMonthlyOrder(monthlyOrder: Long? = null) = copy(monthlyOrder = monthlyOrder)

    fun updateQuarterlyOrder(quarterlyOrder: Long? = null) = copy(quarterlyOrder = quarterlyOrder)

    fun pendingIssue() = copy(statisticalStatus = ServiceReportStatisticalStatus.PENDING)

    fun successIssue() = copy(statisticalStatus = ServiceReportStatisticalStatus.READY)
}
