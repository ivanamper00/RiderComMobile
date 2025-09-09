package org.amper.ridercom.auth.ui.registration

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.auth.domain.AuthRepository
import org.amper.ridercom.auth.domain.model.RegistrationDetail
import org.amper.ridercom.auth.ui.registration.account.AccountDetailsState
import org.amper.ridercom.auth.ui.registration.detail.UserDetailsState
import org.amper.ridercom.core.domain.DataError
import org.amper.ridercom.core.domain.onError
import org.amper.ridercom.core.domain.onSuccess
import org.amper.ridercom.core.util.validation.field.ConfirmPasswordFieldValidation
import org.amper.ridercom.core.util.validation.field.DateOfBirthValidation
import org.amper.ridercom.core.util.validation.field.EmailValidation
import org.amper.ridercom.core.util.validation.field.FieldRequiredValidation
import org.amper.ridercom.core.util.validation.field.NameValidation
import org.amper.ridercom.core.util.validation.field.PasswordFieldValidation
import org.amper.ridercom.core.util.validation.field.PhoneNumberValidation
import org.koin.core.context.loadKoinModules

class RegistrationViewModel(
    private val authRepo: AuthRepository
): ViewModel() {

    private var _userState = MutableStateFlow(UserDetailsState())
    val userState = _userState
    private var _accountDetails = MutableStateFlow(AccountDetailsState())
    val accountDetails = _accountDetails

    private var _state = MutableStateFlow(RegistrationState())
    val state = _state


    fun onAction(action: RegistrationAction) {
        when(action) {

            is RegistrationAction.OnAddressChange -> _userState.update {
                it
                    .clearErrorOnKey(it::address.name)
                    .copy(address = action.value)
            }

            is RegistrationAction.OnContactNumberChange -> _userState.update {
                it
                    .clearErrorOnKey(it::contactNumber.name)
                    .copy(contactNumber = action.value)
            }

            is RegistrationAction.OnDateOfBirthChange -> _userState.update {
                it
                    .clearErrorOnKey(it::dateOfBirth.name)
                    .copy(dateOfBirth = action.value)
            }

            is RegistrationAction.OnFirstNameChange -> _userState.update {
                it
                    .clearErrorOnKey(it::firstName.name)
                    .copy(firstName = action.value)
            }

            is RegistrationAction.OnLastNameChange -> _userState.update {
                it
                    .clearErrorOnKey(it::lastName.name)
                    .copy(lastName = action.value)
            }

            is RegistrationAction.OnPrevious -> _userState.update {
                it.copy(
                    isValidationSuccess = false,
                    validators = emptyList()
                )
            }

            is RegistrationAction.OnEmailChange -> _accountDetails.update {
                it
                    .clearErrorOnKey(it::email.name)
                    .copy(email = action.value)
            }
            is RegistrationAction.OnUsernameChange -> _accountDetails.update {
                it
                    .clearErrorOnKey(it::username.name)
                    .copy(username = action.value)
            }

            is RegistrationAction.OnPasswordChange -> _accountDetails.update {
                it
                    .clearErrorOnKey(it::password.name)
                    .copy(password = action.value)
            }

            is RegistrationAction.OnConfirmPasswordChange -> _accountDetails.update {
                it
                    .clearErrorOnKey(it::confirmPassword.name)
                    .copy(confirmPassword = action.value)
            }

            is RegistrationAction.OnSubmit -> {
                validateAccountDetails()
            }

            is RegistrationAction.OnUserDetailsDone -> {
                validateUserDetails()
            }

            RegistrationAction.OnRemoveErrorModal -> {
                _userState.update {
                    it.copy(
                        showErrors = false
                    )
                }
            }
        }
    }

    private fun UserDetailsState.clearErrorOnKey(key: String): UserDetailsState {
        return this.copy(
            validators = validators.filterNot { v -> v.key == key },
        )
    }
    private fun AccountDetailsState.clearErrorOnKey(key: String): AccountDetailsState {
        return this.copy(
            validators = validators.filterNot { v -> v.key == key },
        )
    }

    private fun validateAccountDetails() {
        with(accountDetails.value){
            val validations = mutableListOf(
                FieldRequiredValidation(
                    value = username,
                    key = AccountDetailsState::username.name
                ), EmailValidation(
                    value = email,
                    key = AccountDetailsState::email.name
                ),
                PasswordFieldValidation(
                    value = password,
                    key = AccountDetailsState::password.name
                ),
                ConfirmPasswordFieldValidation(
                    value = confirmPassword,
                    compare = password,
                    key = AccountDetailsState::confirmPassword.name
                )
            ).map { it.validate() }

            val result = validations.filter { v -> v.isValid.not() }
            _accountDetails.update {
                it.copy(
                    validators = result,
                )
            }

            if(result.isEmpty()){
                register()
            }
        }
    }

    private fun validateUserDetails() {
        with(userState.value){

            val validations = mutableListOf(
                NameValidation(
                    value = firstName,
                    key = UserDetailsState::firstName.name
                ),
                NameValidation(
                    value = lastName,
                    key = UserDetailsState::lastName.name
                ),
                DateOfBirthValidation(
                    value = dateOfBirth,
                    key = UserDetailsState::dateOfBirth.name
                ),
                PhoneNumberValidation(
                    value = contactNumber,
                    key = UserDetailsState::contactNumber.name
                ),
                FieldRequiredValidation(
                    value = address,
                    key = UserDetailsState::address.name
                )
            ).map { it.validate() }

            val result = validations.filter { v -> v.isValid.not() }
            _userState.update {
                it.copy(
                    validators = result,
                    isValidationSuccess = result.isEmpty(),
                    showErrors = result.isNotEmpty()
                )
            }
        }
    }

    private fun register(){
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            authRepo.register(RegistrationDetail(
                username = accountDetails.value.username,
                email = accountDetails.value.email,
                password = accountDetails.value.password,
                firstName = userState.value.firstName,
                lastName = userState.value.lastName,
                address = userState.value.address,
                dateOfBirth = userState.value.dateOfBirth!!,
                contactNumber = userState.value.contactNumber,
            )).onSuccess {
                login(
                    username = accountDetails.value.username,
                    password = accountDetails.value.password
                )
            }.onError(::onError)
        }
    }

    private fun login(username: String, password: String) {
        viewModelScope.launch {
            authRepo.login(
                username = username,
                password = password
            ).onSuccess { user ->
                _state.update {
                    it.copy(
                        user = user,
                        isLoading = false
                    )
                }
            }.onError(::onError)
        }
    }

    private fun onError(error: DataError) {
        _state.update {
            it.copy(
                isLoading = false,
                error = error
            )
        }
    }
}