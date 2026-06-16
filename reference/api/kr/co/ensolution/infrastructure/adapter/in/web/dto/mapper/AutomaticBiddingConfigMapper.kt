package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.AutomaticBiddingConfig
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.AutomaticBiddingConfigResponse

fun AutomaticBiddingConfig.toResponse() =
    AutomaticBiddingConfigResponse(
        maxCreationAutomaticBiddingCount = maxCreationAutomaticBiddingCount,
        automaticBiddingCount = automaticBiddingCount,
        automaticBiddingDelay = automaticBiddingDelay,
    )
