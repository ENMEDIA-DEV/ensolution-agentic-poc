package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "서비스 조회 DTO")
data class ServiceRequest(
    @Schema(description = "키")
    val id: Long? = null,
    @Schema(description = "이름")
    val name: String? = null,
    @Schema(description = "사용자 키")
    val userId: Long? = null,
    @Schema(description = "플랜 키")
    val planId: Long? = null,
    @Schema(description = "플랜 분류 키")
    val planCategoryId: Long? = null,
)
