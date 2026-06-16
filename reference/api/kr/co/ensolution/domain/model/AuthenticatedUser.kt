package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.Role

data class AuthenticatedUser(
    val id: Long,
    val username: String,
    val name: String,
    val email: String,
    val userRoles: Set<AuthenticatedUserRole>,
) {
    fun hasRole(role: Role) = userRoles.any { it.role == role }
}
