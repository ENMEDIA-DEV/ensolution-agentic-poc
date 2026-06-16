package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.JoinCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.Join

fun Join.toCommand() =
    JoinCommand(
        type = type,
        username = username,
        password = password,
        name = name,
        email = email,
        phone = phone,
        companyName = companyName,
        businessNumber = businessNumber,
        representativeName = representativeName,
        representativeEmail = representativeEmail,
        representativePhone = representativePhone,
        homepageUrl = homepageUrl,
        joinType = joinType,
    )
