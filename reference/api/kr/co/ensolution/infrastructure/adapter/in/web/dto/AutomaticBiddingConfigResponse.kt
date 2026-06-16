package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class AutomaticBiddingConfigResponse(
    val maxCreationAutomaticBiddingCount: Long,
    val automaticBiddingCount: Long,
    val automaticBiddingDelay: Long,
)
