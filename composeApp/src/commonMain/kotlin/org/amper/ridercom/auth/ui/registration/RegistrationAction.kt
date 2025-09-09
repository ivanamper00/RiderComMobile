package org.amper.ridercom.auth.ui.registration

import kotlinx.datetime.LocalDate

sealed interface RegistrationAction {
    data class OnFirstNameChange(val value: String): RegistrationAction
    data class OnLastNameChange(val value: String): RegistrationAction
    data class OnEmailChange(val value: String): RegistrationAction
    data class OnUsernameChange(val value: String): RegistrationAction
    data class OnAddressChange(val value: String): RegistrationAction
    data class OnDateOfBirthChange(val value: LocalDate): RegistrationAction
    data class OnContactNumberChange(val value: String): RegistrationAction
    data class OnPasswordChange(val value: String): RegistrationAction
    data class OnConfirmPasswordChange(val value: String): RegistrationAction
    data object OnSubmit: RegistrationAction
    data object OnUserDetailsDone: RegistrationAction
    data object OnPrevious: RegistrationAction

    data object OnRemoveErrorModal: RegistrationAction
}