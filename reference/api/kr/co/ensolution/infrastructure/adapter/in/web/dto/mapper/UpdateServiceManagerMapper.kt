package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServiceManagerCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServiceManager

fun UpdateServiceManager.toCommand() =
    UpdateServiceManagerCommand(
        managerId = managerId,
    )
