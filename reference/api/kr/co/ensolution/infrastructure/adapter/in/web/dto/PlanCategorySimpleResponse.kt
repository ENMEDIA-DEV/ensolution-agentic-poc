package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "플랜 분류 간단 응답 DTO")
data class PlanCategorySimpleResponse(
    @Schema(description = "키")
    val id: Long,
    @Schema(description = "이름")
    val name: String,
)
