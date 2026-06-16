package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.domain.model.Service

interface CancelServicePlanWithdrawalUseCase {
    fun cancelServicePlanWithdrawal(id: Long): Service
}
