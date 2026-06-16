package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.CreateServiceCommand
import kr.co.ensolution.domain.model.Service

interface CreateServiceUseCase {
    fun create(command: CreateServiceCommand): Service
}
