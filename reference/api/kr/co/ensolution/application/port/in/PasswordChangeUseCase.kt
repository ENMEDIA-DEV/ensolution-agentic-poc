package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.PasswordChangeCommand
import kr.co.ensolution.domain.model.UserWithUserRoles

interface PasswordChangeUseCase {
    fun passwordChange(command: PasswordChangeCommand): UserWithUserRoles
}
