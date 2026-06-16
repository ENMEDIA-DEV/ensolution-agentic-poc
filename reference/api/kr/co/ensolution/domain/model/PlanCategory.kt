package kr.co.ensolution.domain.model

import java.time.LocalDateTime

data class PlanCategory(
    val id: Long? = null,
    val name: String,
    val createdByUser: User? = null,
    val updatedByUser: User? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val sortOrder: Long,
) {
    fun updateName(name: String) = copy(name = name)

    fun updateSortOrder(sortOrder: Long) = copy(sortOrder = sortOrder)
}
