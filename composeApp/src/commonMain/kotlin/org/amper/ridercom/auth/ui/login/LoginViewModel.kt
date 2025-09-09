package org.amper.ridercom.auth.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.auth.data.dto.LoginRequest
import org.amper.ridercom.auth.domain.AuthRepository
import org.amper.ridercom.core.domain.onError
import org.amper.ridercom.core.domain.onSuccess
import org.amper.ridercom.core.util.validation.field.FieldRequiredValidation

class LoginViewModel(
    private val authRepo: AuthRepository
): ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState = _loginState

    fun onAction(action: LoginAction) {
        when(action){
            LoginAction.OnLogin -> validateLogin()
            is LoginAction.OnEmailChange -> _loginState.update {
                it.copy(
                    email = action.data
                )
            }
            is LoginAction.OnPasswordChange -> _loginState.update {
                it.copy(
                    password = action.data
                )
            }

            LoginAction.OnErrorDialogClosed -> _loginState.update {
                it.copy(
                    error = null
                )
            }
        }
    }

    private fun validateLogin() {
        with(loginState.value){
            val validations = listOf(
                FieldRequiredValidation(email, ::email.name),
                FieldRequiredValidation(password, ::password.name),
            ).map { it.validate() }
            val result = validations.filter { v -> v.isValid.not() }
            _loginState.update { it.copy(validators = result) }
            if(result.isEmpty()){
                doLogin()
            }
        }
    }

    private fun doLogin(){
        viewModelScope.launch {
            _loginState.update {
                it.copy(isLoading = true)
            }
            authRepo.login(
                loginState.value.email,
                loginState.value.password,
            ).onSuccess { user ->
                _loginState.update {
                    it.copy(
                        user = user,
                        isLoading = false
                    )
                }
            }.onError { error ->
                _loginState.update {
                    it.copy(
                        error = error,
                        isLoading = false
                    )
                }
            }
        }
    }
}