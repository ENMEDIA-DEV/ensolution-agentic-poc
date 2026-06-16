package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.LoginCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Login

fun Login.toCommand() =
    LoginCommand(
        username = username,
        password = password,
    )
