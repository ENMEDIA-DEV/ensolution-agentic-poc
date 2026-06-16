package kr.co.ensolution.domain.model

data class Page<T>(
    val totalPages: Int,
    val totalElements: Long,
    val isFirst: Boolean,
    val isLast: Boolean,
    val pageable: Pageable,
    val numberOfElements: Int,
    val size: Int,
    val content: List<T>,
    val number: Int,
    val sort: Sort,
    val isEmpty: Boolean,
) {
    fun filterNotNullPage() =
        Page(
            totalPages = totalPages,
            totalElements = totalElements,
            isFirst = isFirst,
            isLast = isLast,
            pageable = pageable,
            numberOfElements = numberOfElements,
            size = size,
            content = content.filterNotNull(),
            number = number,
            sort = sort,
            isEmpty = isEmpty,
        )

    fun <P> map(map: (T) -> P) =
        Page(
            totalPages = totalPages,
            totalElements = totalElements,
            isFirst = isFirst,
            isLast = isLast,
            pageable = pageable,
            numberOfElements = numberOfElements,
            size = size,
            content = content.map(map),
            number = number,
            sort = sort,
            isEmpty = isEmpty,
        )
}
