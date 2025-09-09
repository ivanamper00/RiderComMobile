package org.amper.ridercom.core.util.validation.field

import org.amper.ridercom.core.util.validation.Validation
import org.amper.ridercom.core.util.validation.ValidationError
import org.amper.ridercom.core.util.validation.ValidationResult

class PasswordFieldValidation(
    private val value: String,
    private val key: String,
) : Validation() {

    override fun validate(): ValidationResult {
        val mutableErrorList = mutableListOf<ValidationError>()

        value.isRequired()?.let {
            mutableErrorList.add(it)
        }

        value.isCharRangeMet(8..25)?.let {
            mutableErrorList.add(it)
        }

        return ValidationResult(
            isValid = mutableErrorList.isEmpty(),
            errors = mutableErrorList,
            key = key
        )
    }
}

