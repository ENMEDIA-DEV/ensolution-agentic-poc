package kr.co.ensolution.domain.model

import java.time.LocalDateTime

data class UserGroup(
    val id: Long? = null,
    val name: String,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
) {
    fun updateName(name: String) = copy(name = name)

    fun softDelete() = copy(deletedAt = LocalDateTime.now())
}
