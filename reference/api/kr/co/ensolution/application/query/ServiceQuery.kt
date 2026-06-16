package kr.co.ensolution.application.query

data class ServiceQuery(
    val id: Long? = null,
    val name: String? = null,
    val userId: Long? = null,
    val planId: Long? = null,
    val planCategoryId: Long? = null,
)
