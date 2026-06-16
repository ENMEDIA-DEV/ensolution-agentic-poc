package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.FindPasswordCommand

interface FindPasswordUseCase {
    fun findPassword(command: FindPasswordCommand): String
}
