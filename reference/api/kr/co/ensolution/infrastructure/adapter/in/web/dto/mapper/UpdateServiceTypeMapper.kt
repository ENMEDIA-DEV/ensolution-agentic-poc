package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceTypeCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceType

fun UpdateServiceType.toCommand() =
    UpdateServiceTypeCommand(
        type = type,
    )
