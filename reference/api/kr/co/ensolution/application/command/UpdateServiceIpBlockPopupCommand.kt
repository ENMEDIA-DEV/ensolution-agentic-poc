package kr.co.ensolution.application.command

data class UpdateServiceIpBlockPopupCommand(
    val title: String? = null,
    val content: String? = null,
    val count: Long? = null,
    val isActive: Boolean? = null,
)
