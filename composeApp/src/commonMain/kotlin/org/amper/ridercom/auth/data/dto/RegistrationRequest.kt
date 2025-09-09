package org.amper.ridercom.auth.data.dto

import kotlinx.serialization.Serializable
import org.amper.ridercom.auth.domain.model.RegistrationDetail

@Serializable
data class RegistrationRequest (
    val username: String,
    val email: String,
    val contactNumber: String,
    val password: String,
    val userInfo: UserInfo
)

fun RegistrationDetail.toRegistrationRequest(): RegistrationRequest {
    return RegistrationRequest(
        username = username,
        email = email,
        contactNumber = contactNumber,
        password = password,
        userInfo = UserInfo(
            firstName = firstName,
            lastName = lastName,
            address = address,
            dateOfBirth = dateOfBirth
        )
    )
}