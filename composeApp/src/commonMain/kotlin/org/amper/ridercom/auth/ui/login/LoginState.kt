package org.amper.ridercom.auth.ui.login

import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.ErrorState
import org.amper.ridercom.core.domain.LoadingState
import org.amper.ridercom.core.util.validation.ValidationResult

data class LoginState(
    val email: String = "",
    val password: String = "",
    val isLoginSuccessful: Boolean = false,
    val user: UserDetail? = null,
    override val isLoading: Boolean = false,
    var validators: List<ValidationResult> = emptyList(),
    override val error: DataError? = null,
): LoadingState, ErrorState

fun LoginState.hasErrorOnKey(key: String): Boolean {
    return validators.any { it.key == key }
}