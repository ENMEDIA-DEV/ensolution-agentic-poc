package kr.co.ensolution.application.command

data class OauthTokenCommand(
    val grantType: String,
    val refreshToken: String,
)
