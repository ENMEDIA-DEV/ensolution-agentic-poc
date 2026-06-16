package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Oauth Google DTO")
data class OauthGoogle(
    @Schema(description = "scope")
    val scope: String,
    @Schema(description = "redirectUri")
    val redirectUri: String,
    @Schema(description = "state")
    val state: String?,
)
