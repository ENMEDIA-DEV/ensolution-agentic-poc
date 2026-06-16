package kr.co.ensolution.application.command

data class PasswordChangeCommand(
    val username: String,
    val phone: String,
    val id: String,
    val password: String,
)
