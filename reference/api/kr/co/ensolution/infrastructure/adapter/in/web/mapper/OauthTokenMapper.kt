package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.OauthTokenCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.OauthToken

fun OauthToken.toCommand() =
    OauthTokenCommand(
        grantType = grantType,
        refreshToken = refreshToken,
    )
