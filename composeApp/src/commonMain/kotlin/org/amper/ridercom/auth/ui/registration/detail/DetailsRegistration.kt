package org.amper.ridercom.auth.ui.registration.detail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import org.amper.ridercom.auth.ui.registration.RegistrationAction
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.CustomModal
import org.amper.ridercom.core.ui.DatePickerTextField
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.core.ui.ModalType
import org.amper.ridercom.core.util.extension.toDate
import org.amper.ridercom.core.util.extension.toStrDate
import org.amper.ridercom.core.util.validation.ValidationResult
import org.amper.ridercom.core.util.validation.field.FieldRequiredValidation
import org.amper.ridercom.core.util.validation.field.NameValidation
import org.amper.ridercom.core.util.validation.getErrorMessage
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.address_label
import ridercom.composeapp.generated.resources.contact_number_label
import ridercom.composeapp.generated.resources.date_of_birth_label
import ridercom.composeapp.generated.resources.first_name_label
import ridercom.composeapp.generated.resources.last_name_label

@Composable
fun DetailsRegistration(
    modifier: Modifier = Modifier,
    user: UserDetailsState,
    onAction: (RegistrationAction) -> Unit = {},
    onDateSelection: () -> Unit = {},
){

    Column (
        modifier = modifier.verticalScroll(rememberScrollState())
            .padding(vertical = spacing16dp),
        verticalArrangement = Arrangement.spacedBy(spacing24dp)
    ) {

        AnimatedVisibility(user.showErrors){
            CustomModal(
                modalType = ModalType.ERROR,
                title = "Errors",
                message = user.validators.asString(),
                onClose = {
                    onAction(RegistrationAction.OnRemoveErrorModal)
                }
            )
        }

        CardInputText(
            data = InputTextData(
                value = user.firstName,
                label = stringResource(Res.string.first_name_label),
                onChange = {
                    onAction(RegistrationAction.OnFirstNameChange(it))
                },
                hasError = user.hasErrorOnKey(user::firstName.name)
            )
        )

        CardInputText(
            data = InputTextData(
                value = user.lastName,
                label = stringResource(Res.string.last_name_label),
                onChange = {
                    onAction(RegistrationAction.OnLastNameChange(it))
                },
                hasError = user.hasErrorOnKey(user::lastName.name)
            )
        )

        CardInputText(
            data = InputTextData(
                value = user.address,
                label = stringResource(Res.string.address_label),
                onChange = {
                    onAction(RegistrationAction.OnAddressChange(it))
                },
                hasError = user.hasErrorOnKey(user::address.name)
            )
        )

        DatePickerTextField(
            onDateSelection = onDateSelection,
            data = InputTextData(
                value = user.dateOfBirth?.toStrDate().orEmpty(),
                label = stringResource(Res.string.date_of_birth_label),
                onChange = {
                    onAction(RegistrationAction.OnDateOfBirthChange(it.toDate()))
                },
                hasError = user.hasErrorOnKey(user::dateOfBirth.name)
            ),
        )

        CardInputText(
            data = InputTextData(
                value = user.contactNumber,
                label = stringResource(Res.string.contact_number_label),
                onChange = {
                    onAction(RegistrationAction.OnContactNumberChange(it))
                },
                keyboardType = KeyboardType.Phone,
                hasError = user.hasErrorOnKey(user::contactNumber.name)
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
        UserDetailsState::lastName.name -> stringResource(Res.string.first_name_label)
        UserDetailsState::firstName.name -> stringResource(Res.string.last_name_label)
        UserDetailsState::address.name ->  stringResource(Res.string.address_label)
        UserDetailsState::dateOfBirth.name -> stringResource(Res.string.date_of_birth_label)
        UserDetailsState::contactNumber.name -> stringResource(Res.string.contact_number_label)
        else -> ""
    }
}

@Composable
@Preview
private fun AccountRegistrationPreview(){
    RiderComTheme {
        ElevatedCard(
            modifier = Modifier
        ) {
            DetailsRegistration(
                modifier = Modifier.fillMaxWidth()
                    .padding(spacing16dp),
                user = UserDetailsState().copy(
                    validators = listOf(
                        NameValidation("", UserDetailsState::firstName.name),
                        NameValidation("", UserDetailsState::lastName.name),
                        FieldRequiredValidation("", UserDetailsState::address.name),
                    ).map { it.validate() }
                ),
                onAction = {},
            )
        }
    }
}