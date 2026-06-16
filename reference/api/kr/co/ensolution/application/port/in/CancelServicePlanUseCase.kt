package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.domain.model.Service

interface CancelServicePlanUseCase {
    fun cancelServicePlan(id: Long): Service
}
