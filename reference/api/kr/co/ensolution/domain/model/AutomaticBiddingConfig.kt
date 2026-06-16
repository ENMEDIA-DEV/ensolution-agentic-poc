package kr.co.ensolution.domain.model

data class AutomaticBiddingConfig(
    val maxCreationAutomaticBiddingCount: Long = 0,
    val automaticBiddingCount: Long = 0,
    val automaticBiddingDelay: Long = 15 * 60 * 1000,
) {
    fun updateMaxCreationAutomaticBiddingCount(maxCreationAutomaticBiddingCount: Long) =
        copy(maxCreationAutomaticBiddingCount = maxCreationAutomaticBiddingCount)

    fun updateAutomaticBiddingCount(automaticBiddingCount: Long) = copy(automaticBiddingCount = automaticBiddingCount)

    fun updateAutomaticBiddingDelay(automaticBiddingDelay: Long) = copy(automaticBiddingDelay = automaticBiddingDelay)
}
