package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import java.time.LocalDateTime

data class JwtResponse(
    val grantType: String,
    val accessToken: String,
    val accessTokenExpiresAt: LocalDateTime,
    val accessTokenExpiresIn: Long,
    val refreshToken: String,
    val refreshTokenExpiresAt: LocalDateTime,
    val refreshTokenExpiresIn: Long,
    val createdAt: LocalDateTime,
)
