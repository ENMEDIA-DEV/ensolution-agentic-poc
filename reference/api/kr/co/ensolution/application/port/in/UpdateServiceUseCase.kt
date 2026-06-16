package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateServiceCommand
import kr.co.ensolution.domain.model.Service

interface UpdateServiceUseCase {
    fun update(
        id: Long,
        command: UpdateServiceCommand,
    ): Service
}
