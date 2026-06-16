package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "로그인 DTO")
data class Login(
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "비밀번호")
    val password: String,
)
