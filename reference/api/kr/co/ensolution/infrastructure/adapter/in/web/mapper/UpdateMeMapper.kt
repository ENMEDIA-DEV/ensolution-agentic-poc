package kr.co.ensolution.infrastructure.adapter.`in`.web.mapper

import kr.co.ensolution.application.command.UpdateMeCommand
import kr.co.ensolution.infrastructure.adapter.`in`.web.dto.UpdateMe

fun UpdateMe.toCommand() =
    UpdateMeCommand(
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
