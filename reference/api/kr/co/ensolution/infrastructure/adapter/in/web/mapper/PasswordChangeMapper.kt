package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.PasswordChangeCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PasswordChange

fun PasswordChange.toCommand() =
    PasswordChangeCommand(
        username = username,
        phone = phone,
        id = id,
        password = password,
    )
