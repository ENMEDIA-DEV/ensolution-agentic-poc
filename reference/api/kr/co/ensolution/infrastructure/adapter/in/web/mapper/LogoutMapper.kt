package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.LogoutCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Logout

fun Logout.toCommand() =
    LogoutCommand(
        grantType = grantType,
        refreshToken = refreshToken,
    )
