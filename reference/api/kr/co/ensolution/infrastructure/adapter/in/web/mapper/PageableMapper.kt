package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.domain.model.Pageable
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PageableResponse

fun Pageable.toResponse() =
    PageableResponse(
        sort = sort,
        pageNumber = pageNumber,
        pageSize = pageSize,
    )
