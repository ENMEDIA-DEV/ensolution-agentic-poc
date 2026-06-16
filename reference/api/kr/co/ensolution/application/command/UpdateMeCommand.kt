package kr.co.ensolution.application.command

data class UpdateMeCommand(
    val password: String? = null,
    val name: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val companyName: String? = null,
    val businessNumber: String? = null,
    val representativeName: String? = null,
    val representativeEmail: String? = null,
    val representativePhone: String? = null,
    val homepageUrl: String? = null,
    val joinType: String? = null,
)
