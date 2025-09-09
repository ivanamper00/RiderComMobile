package org.amper.ridercom.auth.ui.registration.detail

import kotlinx.datetime.LocalDate
import org.amper.ridercom.core.util.validation.ValidationResult

data class UserDetailsState(
    val firstName: String = "",
    val lastName: String = "",
    val address: String = "",
    val dateOfBirth: LocalDate? = null,
    val contactNumber: String = "",
    val validators: List<ValidationResult> = emptyList(),
    val isValidationSuccess: Boolean = false,
    val showErrors: Boolean = false
)

fun UserDetailsState.hasErrorOnKey(key: String): Boolean {
    return validators.any { it.key == key }
}

fun UserDetailsState.hasErrors(): Boolean {
    return validators.isNotEmpty()
}