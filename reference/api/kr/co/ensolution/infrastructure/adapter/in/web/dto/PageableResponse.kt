package kr.co.ensolution.infrastructure.adapter.`in`.web.dto

data class PageableResponse(
    val sort: List<String>,
    val pageNumber: Int,
    val pageSize: Int,
)
