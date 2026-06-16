package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.LogoutCommand
import kr.co.ensolution.domain.model.AuthenticatedUser

interface LogoutUseCase {
    fun logout(
        command: LogoutCommand,
        authenticatedUser: AuthenticatedUser,
    )
}
