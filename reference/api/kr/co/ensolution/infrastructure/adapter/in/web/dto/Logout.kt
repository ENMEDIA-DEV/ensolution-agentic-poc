package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "로그아웃 DTO")
data class Logout(
    @Schema(description = "grantType")
    val grantType: String,
    @Schema(description = "refreshToken")
    val refreshToken: String,
)
