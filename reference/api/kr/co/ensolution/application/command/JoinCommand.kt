package kr.co.ensolution.application.command

import kr.co.ensolution.domain.enum.UserType

data class JoinCommand(
    val type: UserType,
    val username: String,
    val password: String,
    val name: String,
    val email: String,
    val phone: String,
    val companyName: String? = null,
    val businessNumber: String? = null,
    val representativeName: String? = null,
    val representativeEmail: String? = null,
    val representativePhone: String? = null,
    val homepageUrl: String? = null,
    val joinType: String? = null,
)
