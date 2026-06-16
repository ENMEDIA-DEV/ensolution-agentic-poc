package kr.co.ensolution.application.command

data class OauthGoogleCommand(
    val scope: String,
    val redirectUri: String,
    val state: String?,
)
