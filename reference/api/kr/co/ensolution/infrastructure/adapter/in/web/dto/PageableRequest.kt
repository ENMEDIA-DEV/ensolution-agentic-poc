package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

import io.swagger.v3.oas.annotations.media.Schema

data class PageableRequest(
    @Schema(
        required = false,
        description = "Zero-based page index (0..N)",
        defaultValue = "0",
    )
    val page: Int = 0,
    @Schema(
        required = false,
        description = "The size of the page to be returned",
        defaultValue = "20",
    )
    val size: Int = 20,
    @Schema(
        required = false,
        description = "Sorting criteria in the format: property,(asc|desc). Default sort order is ascending. Multiple sort criteria are supported.",
    )
    val sort: List<String> = listOf(),
)
