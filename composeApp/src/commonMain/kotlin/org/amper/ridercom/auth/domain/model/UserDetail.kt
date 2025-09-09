package org.amper.ridercom.auth.domain.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class UserDetail(
    val userId: Long? = null,
    val username: String? = null,
    val contactNumber: String? = null,
    val email: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val address: String? = null,
    val dateOfBirth: LocalDate? = null,
    val profilePic: String? = null,
)
