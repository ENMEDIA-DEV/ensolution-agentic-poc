package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateServicePlanCommand
import kr.co.ensolution.domain.model.Service

interface UpdateServicePlanUseCase {
    fun updateServicePlan(
        id: Long,
        command: UpdateServicePlanCommand,
    ): Service
}
