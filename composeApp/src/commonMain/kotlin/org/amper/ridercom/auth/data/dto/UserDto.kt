package org.amper.ridercom.auth.data.dto

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Long? = null,
    val username: String? = null,
    val contactNumber: String? = null,
    val email: String? = null,
    val userInfo: UserInfo? = null,
)

@Serializable
data class UserInfo(
    val firstName: String? = null,
    val lastName: String? = null,
    val address: String? = null,
    val dateOfBirth: LocalDate? = null,
    val profilePic: String? = null
)