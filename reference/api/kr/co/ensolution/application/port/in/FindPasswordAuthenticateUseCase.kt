package kr.co.ensolution.application.port.`in`

import kr.co.ensolution.application.command.FindPasswordAuthenticateCommand

interface FindPasswordAuthenticateUseCase {
    fun findPasswordAuthenticate(command: FindPasswordAuthenticateCommand)
}
