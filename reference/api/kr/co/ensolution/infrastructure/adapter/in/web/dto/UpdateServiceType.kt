package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import kr.co.ensolution.domain.enum.ServiceType

@Schema(description = "서비스 유형 수정 DTO")
data class UpdateServiceType(
    @Schema(description = "유형")
    val type: ServiceType? = null,
)
