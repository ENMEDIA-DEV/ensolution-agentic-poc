package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.UpdateMeCommand
import kr.co.ensolution.domain.model.AuthenticatedUser
import kr.co.ensolution.domain.model.UserWithUserRoles

interface UpdateMeUseCase {
    fun updateMe(
        command: UpdateMeCommand,
        authenticatedUser: AuthenticatedUser,
    ): UserWithUserRoles
}
