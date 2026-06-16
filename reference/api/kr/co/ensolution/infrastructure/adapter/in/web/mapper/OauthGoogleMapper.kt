package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.OauthGoogleCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.OauthGoogle

fun OauthGoogle.toCommand() =
    OauthGoogleCommand(
        scope = scope,
        redirectUri = redirectUri,
        state = state,
    )
