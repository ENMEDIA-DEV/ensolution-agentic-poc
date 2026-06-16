package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "아이디 찾기 DTO")
data class FindUsername(
    @Schema(description = "이메일")
    val email: String,
)
