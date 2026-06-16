package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.application.command.UpdateServicePlanCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateServicePlan

fun UpdateServicePlan.toCommand() =
    UpdateServicePlanCommand(
        planId = planId,
        isPlanCancel = isPlanCancel,
        planEndAt = planEndAt,
    )
