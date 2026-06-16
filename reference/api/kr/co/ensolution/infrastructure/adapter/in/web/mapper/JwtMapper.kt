package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.Jwt
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.JwtResponse

fun Jwt.toResponse() =
    JwtResponse(
        grantType = grantType,
        accessToken = accessToken,
        accessTokenExpiresAt = accessTokenExpiresAt,
        accessTokenExpiresIn = accessTokenExpiresIn,
        refreshToken = refreshToken,
        refreshTokenExpiresAt = refreshTokenExpiresAt,
        refreshTokenExpiresIn = refreshTokenExpiresIn,
        createdAt = createdAt,
    )
