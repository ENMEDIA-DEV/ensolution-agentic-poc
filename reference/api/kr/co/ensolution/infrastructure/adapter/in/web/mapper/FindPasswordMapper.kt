package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.FindPasswordCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindPassword

fun FindPassword.toCommand() =
    FindPasswordCommand(
        username = username,
        phone = phone,
    )
