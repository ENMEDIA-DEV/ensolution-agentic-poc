package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.domain.model.AuthenticatedUser
import kr.co.ensolution.domain.model.UserWithUserRoles

interface GetMeUseCase {
    fun getMe(authenticatedUser: AuthenticatedUser): UserWithUserRoles
}
