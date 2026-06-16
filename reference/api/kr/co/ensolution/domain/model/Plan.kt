package kr.co.ensolution.domain.model

import java.time.LocalDateTime

data class Plan(
    val id: Long? = null,
    val planCategory: PlanCategory,
    val beforePrice: Long,
    val price: Long,
    val title: String,
    val color: String,
    val pv: Long,
    val monthlyMaxKeywordSearchCount: Long,
    val monthlyMaxAutomaticBiddingCount: Long = 0,
    val maxKeywordTrackCount: Long,
    val maxReportCount: Long,
    val maxKeywordReportCount: Long,
    val maxNaverCustomerCount: Long,
    val maxGoogleAdsCount: Long,
    val maxKakaoBusinessCount: Long,
    val maxServiceKakaoTalksCount: Long = 10,
    val maxServiceSmsesCount: Long = 10,
    val automaticBiddingConfig: AutomaticBiddingConfig = AutomaticBiddingConfig(),
    val createdByUser: User? = null,
    val updatedByUser: User? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
    val sortOrder: Long,
    val isActive: Boolean = true,
    val planDescriptions: Set<PlanDescription> = setOf(),
) {
    fun updatePlanCategory(planCategory: PlanCategory) = copy(planCategory = planCategory)

    fun updateBeforePrice(beforePrice: Long) = copy(beforePrice = beforePrice)

    fun updatePrice(price: Long) = copy(price = price)

    fun updateTitle(title: String) = copy(title = title)

    fun updateColor(color: String) = copy(color = color)

    fun updatePv(pv: Long) = copy(pv = pv)

    fun updateMonthlyMaxKeywordSearchCount(monthlyMaxKeywordSearchCount: Long) =
        copy(monthlyMaxKeywordSearchCount = monthlyMaxKeywordSearchCount)

    fun updateMonthlyMaxAutomaticBiddingCount(monthlyMaxAutomaticBiddingCount: Long) =
        copy(monthlyMaxAutomaticBiddingCount = monthlyMaxAutomaticBiddingCount)

    fun updateMaxKeywordTrackCount(maxKeywordTrackCount: Long) = copy(maxKeywordTrackCount = maxKeywordTrackCount)

    fun updateMaxReportCount(maxReportCount: Long) = copy(maxReportCount = maxReportCount)

    fun updateMaxKeywordReportCount(maxKeywordReportCount: Long) = copy(maxKeywordReportCount = maxKeywordReportCount)

    fun updateMaxNaverCustomerCount(maxNaverCustomerCount: Long) = copy(maxNaverCustomerCount = maxNaverCustomerCount)

    fun updateMaxGoogleAdsCount(maxGoogleAdsCount: Long) = copy(maxGoogleAdsCount = maxGoogleAdsCount)

    fun updateMaxKakaoBusinessCount(maxKakaoBusinessCount: Long) = copy(maxKakaoBusinessCount = maxKakaoBusinessCount)

    fun updateMaxServiceKakaoTalksCount(maxServiceKakaoTalksCount: Long) = copy(maxServiceKakaoTalksCount = maxServiceKakaoTalksCount)

    fun updateMaxServiceSmsesCount(maxServiceSmsesCount: Long) = copy(maxServiceSmsesCount = maxServiceSmsesCount)

    fun updateAutomaticBiddingConfig(automaticBiddingConfig: AutomaticBiddingConfig) = copy(automaticBiddingConfig = automaticBiddingConfig)

    fun updateSortOrder(sortOrder: Long) = copy(sortOrder = sortOrder)

    fun updateIsActive(isActive: Boolean) = copy(isActive = isActive)

    fun updatePlanDescriptions(planDescriptions: Set<PlanDescription>) = copy(planDescriptions = planDescriptions)
}
