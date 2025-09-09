package org.amper.ridercom.core.util.validation

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.age_requirement_error
import ridercom.composeapp.generated.resources.char_length_not_met_error
import ridercom.composeapp.generated.resources.field_required_error
import ridercom.composeapp.generated.resources.invalid_format_error
import ridercom.composeapp.generated.resources.passwords_not_match_error

sealed interface ValidationError {
    data object Required: ValidationError
    data class InvalidFormat(val formatType: StringResource): ValidationError
    data class CharLengthNotMet(val rangeRequired: IntRange): ValidationError
    data class AgeNotMet(val ageRange: IntRange): ValidationError
    data object PasswordNotValid: ValidationError
    data object PasswordsNotMatched: ValidationError
}

@Composable
fun ValidationError.getErrorMessage(field: String): String{
    return when(this){
        is ValidationError.AgeNotMet -> stringResource(Res.string.age_requirement_error, field, this.ageRange.start, this.ageRange.last)
        is ValidationError.CharLengthNotMet -> stringResource(Res.string.char_length_not_met_error, field, this.rangeRequired.start, this.rangeRequired.last)
        is ValidationError.InvalidFormat -> stringResource(Res.string.invalid_format_error, field)
        is ValidationError.PasswordNotValid -> stringResource(Res.string.invalid_format_error, field)
        is ValidationError.PasswordsNotMatched -> stringResource(Res.string.passwords_not_match_error)
        is ValidationError.Required -> stringResource(Res.string.field_required_error, field)
    }
}