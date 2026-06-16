package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "비밀번호 찾기 인증 DTO")
data class FindPasswordAuthenticate(
    @Schema(description = "아이디")
    val username: String,
    @Schema(description = "휴대폰 번호")
    val phone: String,
    @Schema(description = "인증 키")
    val id: String,
    @Schema(description = "인증 코드")
    val code: String,
)
