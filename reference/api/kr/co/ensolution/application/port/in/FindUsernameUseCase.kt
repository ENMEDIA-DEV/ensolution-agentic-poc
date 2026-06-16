package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.FindUsernameCommand

interface FindUsernameUseCase {
    fun findUsername(command: FindUsernameCommand): String
}
