package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "비밀번호 찾기 DTO")
data class FindPassword(
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "휴대폰 번호")
    val phone: String,
)
