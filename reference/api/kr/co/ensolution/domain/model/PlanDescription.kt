package kr.co.ensolution.domain.model

import java.time.LocalDateTime

data class PlanDescription(
    val id: Long? = null,
    val planId: Long? = null,
    val title: String,
    val createdByUser: User? = null,
    val updatedByUser: User? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val sortOrder: Long,
)
