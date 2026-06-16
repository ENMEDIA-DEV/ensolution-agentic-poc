package kr.co.ensolution.application.command

data class FindPasswordCommand(
    val username: String,
    val phone: String,
)
