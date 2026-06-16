package kr.co.ensolution.domain.model

import java.time.LocalDateTime

data class Jwt(
    val grantType: String,
    val accessToken: String,
    val accessTokenExpiresAt: LocalDateTime,
    val accessTokenExpiresIn: Long,
    val refreshToken: String,
    val refreshTokenExpiresAt: LocalDateTime,
    val refreshTokenExpiresIn: Long,
    val createdAt: LocalDateTime,
)
