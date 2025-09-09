package org.amper.ridercom.auth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDto(
    val token: String? = null,
    val user: UserDto? = null,
)
