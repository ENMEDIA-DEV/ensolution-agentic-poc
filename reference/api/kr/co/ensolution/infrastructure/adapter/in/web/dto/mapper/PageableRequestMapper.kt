package kr.co.ensolution.infrastructure.adapter.`in`.web.dto.mapper

import kr.co.ensolution.domain.model.Pageable
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.PageableRequest

fun PageableRequest.toModel() =
    Pageable(
        sort = sort,
        pageNumber = page,
        pageSize = size,
    )
