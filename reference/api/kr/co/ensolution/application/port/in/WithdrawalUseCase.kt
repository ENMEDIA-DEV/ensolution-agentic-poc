package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.domain.model.AuthenticatedUser

interface WithdrawalUseCase {
    fun withdrawal(authenticatedUser: AuthenticatedUser)
}
