package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.Sort
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.SortResponse

fun Sort.toResponse() =
    SortResponse(
        empty = empty,
        sorted = sorted,
        unsorted = unsorted,
    )
