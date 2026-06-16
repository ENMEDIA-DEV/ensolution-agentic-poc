package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.FindUsernameCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.FindUsername

fun FindUsername.toCommand() =
    FindUsernameCommand(
        email = email,
    )
