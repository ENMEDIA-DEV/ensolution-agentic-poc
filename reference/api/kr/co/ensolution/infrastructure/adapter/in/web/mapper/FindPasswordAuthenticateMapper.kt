package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.FindPasswordAuthenticateCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindPasswordAuthenticate

fun FindPasswordAuthenticate.toCommand() =
    FindPasswordAuthenticateCommand(
        username = username,
        phone = phone,
        id = id,
        code = code,
    )
