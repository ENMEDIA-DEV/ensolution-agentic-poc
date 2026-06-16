package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Oauth Token DTO")
data class OauthToken(
    @Schema(description = "grantType")
    val grantType: String,
    @Schema(description = "refreshToken")
    val refreshToken: String,
)
