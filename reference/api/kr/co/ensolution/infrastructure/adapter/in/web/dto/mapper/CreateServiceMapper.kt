package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.CreateServiceCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.CreateService

fun CreateService.toCommand() =
    CreateServiceCommand(
        type = type,
        managerId = managerId,
        userId = userId,
        name = name,
        planId = planId,
        monthlyPeriod = monthlyPeriod,
    )
