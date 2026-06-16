package kr.co.ensolution.domain.model

data class UserWithUserRoles(
    val user: User,
    val userRoles: Set<UserRole> = setOf(),
) {
    fun updateUser(user: User) = copy(user = user)

    fun updateUserRoles(userRoles: Set<UserRole>) = copy(userRoles = userRoles)
}
