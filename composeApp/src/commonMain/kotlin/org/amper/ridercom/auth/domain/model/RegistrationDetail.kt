package org.amper.ridercom.auth.domain.model

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class RegistrationDetail(
    val username: String,
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val address: String,
    val dateOfBirth: LocalDate,
    val contactNumber: String,
)