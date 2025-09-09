package org.amper.ridercom.auth.ui.registration.account

import org.amper.ridercom.core.util.validation.ValidationResult

data class AccountDetailsState(
    val username: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val validators: List<ValidationResult> = emptyList(),
)

fun AccountDetailsState.hasErrorOnKey(key: String): Boolean {
    return validators.any { it.key == key }
}

fun AccountDetailsState.hasErrors(): Boolean {
    return validators.isNotEmpty()
}