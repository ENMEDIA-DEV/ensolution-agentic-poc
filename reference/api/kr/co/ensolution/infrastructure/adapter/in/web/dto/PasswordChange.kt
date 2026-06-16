package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

data class PasswordChange(
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "휴대폰 번호")
    val phone: String,
    @Schema(description = "인증 키")
    val id: String,
    @Schema(description = "비밀번호")
    val password: String,
)
