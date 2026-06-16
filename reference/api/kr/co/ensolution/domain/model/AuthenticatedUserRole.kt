package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.Role

data class AuthenticatedUserRole(
    val userId: Long,
    val role: Role,
)
