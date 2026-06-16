package kr.co.ensolution.domain.model

import kr.co.ensolution.domain.enum.Role
import java.time.LocalDateTime

data class UserRole(
    val user: User? = null,
    val role: Role,
    val createdAt: LocalDateTime = LocalDateTime.now(),
)
