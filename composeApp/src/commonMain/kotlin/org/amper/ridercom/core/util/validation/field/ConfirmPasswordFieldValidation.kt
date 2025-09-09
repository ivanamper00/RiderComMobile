package org.amper.ridercom.core.util.validation.field

import org.amper.ridercom.core.util.validation.Validation
import org.amper.ridercom.core.util.validation.ValidationError
import org.amper.ridercom.core.util.validation.ValidationResult

class ConfirmPasswordFieldValidation(
    private val value: String,
    private val compare: String,
    private val key: String
) : Validation() {
    override fun validate(): ValidationResult {
        val mutableErrorList = mutableListOf<ValidationError>()

        value.isRequired()?.let {
            mutableErrorList.add(it)
        }

        value.isSamePasswords(compare)?.let {
            mutableErrorList.add(it)
        }

        return ValidationResult(
            isValid = mutableErrorList.isEmpty(),
            errors = mutableErrorList,
            key = key
        )
    }
}

