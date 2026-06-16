package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "서비스 플랜 수정 DTO")
data class UpdateServicePlan(
    @Schema(description = "플랜 키")
    val planId: Long? = null,
    @Schema(description = "플랜 취소 여부")
    val isPlanCancel: Boolean? = null,
    @Schema(description = "플랜 종료일")
    val planEndAt: LocalDateTime? = null,
)
