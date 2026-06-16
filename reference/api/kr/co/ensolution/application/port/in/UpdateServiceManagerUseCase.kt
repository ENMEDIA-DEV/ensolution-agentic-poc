package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateServiceManagerCommand
import kr.co.ensolution.domain.model.Service

interface UpdateServiceManagerUseCase {
    fun updateServiceManager(
        id: Long,
        command: UpdateServiceManagerCommand,
    ): Service
}
