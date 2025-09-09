package org.amper.ridercom.auth.ui.registration.account

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.amper.ridercom.auth.ui.registration.RegistrationAction
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.CustomModal
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.core.ui.ModalType
import org.amper.ridercom.core.ui.PasswordCardInputText
import org.amper.ridercom.core.util.validation.ValidationResult
import org.amper.ridercom.core.util.validation.getErrorMessage
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.confirm_password_label
import ridercom.composeapp.generated.resources.email_label
import ridercom.composeapp.generated.resources.password
import ridercom.composeapp.generated.resources.username_label

@Composable
fun AccountRegistration(
    modifier: Modifier = Modifier,
    onAction: (RegistrationAction) -> Unit,
    accountState: AccountDetailsState
) {
    var shouldShowError by mutableStateOf(accountState.validators.isNotEmpty())

    Column (
        modifier = modifier.verticalScroll(rememberScrollState())
            .padding(vertical = spacing16dp),
        verticalArrangement = Arrangement.spacedBy(spacing24dp)
    ) {

        AnimatedVisibility(shouldShowError){
            CustomModal(
                modalType = ModalType.ERROR,
                title = "Errors",
                message = accountState.validators.asString(),
                onClose = {
                    shouldShowError = !shouldShowError
                }
            )
        }

        CardInputText(
            data = InputTextData(
                value = accountState.username,
                label = stringResource(Res.string.username_label),
                onChange = {
                    onAction(RegistrationAction.OnUsernameChange(it))
                },
                hasError = accountState.hasErrorOnKey(accountState::username.name)
            )
        )

        CardInputText(
            data = InputTextData(
                value = accountState.email,
                label = stringResource(Res.string.email_label),
                onChange = {
                    onAction(RegistrationAction.OnEmailChange(it))
                },
                hasError = accountState.hasErrorOnKey(accountState::email.name)
            )
        )

        PasswordCardInputText(
            data = InputTextData(
                value = accountState.password,
                label = stringResource(Res.string.password),
                onChange = {
                    onAction(RegistrationAction.OnPasswordChange(it))
                },
                hasError = accountState.hasErrorOnKey(accountState::password.name),
            )
        )

        PasswordCardInputText(
            data = InputTextData(
                value = accountState.confirmPassword,
                label = stringResource(Res.string.confirm_password_label),
                onChange = {
                    onAction(RegistrationAction.OnConfirmPasswordChange(it))
                },
                hasError = accountState.hasErrorOnKey(accountState::confirmPassword.name)
            )
        )
    }
}

@Composable
private fun List<ValidationResult>.asString(): String {
    val message = mutableListOf<String>()
    for (result in this) {
        message.add("• ${result.errors.firstOrNull()?.getErrorMessage(result.getKeyAsLabel())}")
    }
    return message.joinToString("\n")
}

@Composable
private fun ValidationResult.getKeyAsLabel(): String {
    return when(this.key){
        AccountDetailsState::username.name -> stringResource(Res.string.username_label)
        AccountDetailsState::email.name -> stringResource(Res.string.email_label)
        AccountDetailsState::password.name ->  stringResource(Res.string.password)
        AccountDetailsState::confirmPassword.name -> stringResource(Res.string.confirm_password_label)
        else -> ""
    }
}


@Composable
@Preview
private fun AccountRegistrationPreview(){
    RiderComTheme {
        AccountRegistration(
            modifier = Modifier.fillMaxWidth(),
            onAction = {},
            accountState = AccountDetailsState()
        )
    }
}