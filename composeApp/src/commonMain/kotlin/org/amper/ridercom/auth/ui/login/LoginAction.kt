package org.amper.ridercom.auth.ui.login

sealed interface LoginAction {
    data class OnEmailChange(val data: String): LoginAction
    data class OnPasswordChange(val data: String): LoginAction
    data object OnLogin: LoginAction
    data object OnErrorDialogClosed: LoginAction

}