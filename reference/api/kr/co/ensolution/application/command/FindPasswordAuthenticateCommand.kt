package kr.co.ensolution.application.command

data class FindPasswordAuthenticateCommand(
    val username: String,
    val phone: String,
    val id: String,
    val code: String,
)
