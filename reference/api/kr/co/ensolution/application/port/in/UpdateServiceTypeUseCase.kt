package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateServiceTypeCommand
import kr.co.ensolution.domain.model.Service

interface UpdateServiceTypeUseCase {
    fun updateServiceType(
        id: Long,
        command: UpdateServiceTypeCommand,
    ): Service
}
