package kr.co.ensolution.application.command

data class LogoutCommand(
    val grantType: String,
    val refreshToken: String,
)
