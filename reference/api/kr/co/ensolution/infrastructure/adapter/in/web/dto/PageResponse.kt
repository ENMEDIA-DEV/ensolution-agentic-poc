package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class PageResponse<T>(
    val totalPages: Int,
    val totalElements: Long,
    val isFirst: Boolean,
    val isLast: Boolean,
    val pageable: PageableResponse,
    val numberOfElements: Int,
    val size: Int,
    val content: List<T>,
    val number: Int,
    val sort: SortResponse,
    val isEmpty: Boolean,
)
