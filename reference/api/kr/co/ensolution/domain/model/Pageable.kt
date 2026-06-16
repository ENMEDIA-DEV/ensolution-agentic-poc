package kr.co.ensolution.domain.model

data class Pageable(
    val sort: List<String> = listOf(),
    val pageNumber: Int,
    val pageSize: Int,
)
