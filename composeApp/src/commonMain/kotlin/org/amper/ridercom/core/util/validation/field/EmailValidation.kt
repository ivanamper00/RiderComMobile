package org.amper.ridercom.core.util.validation.field

import org.amper.ridercom.core.util.regex.RegexPattern
import org.amper.ridercom.core.util.validation.Validation
import org.amper.ridercom.core.util.validation.ValidationError
import org.amper.ridercom.core.util.validation.ValidationResult
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.email_address

class EmailValidation(
    private val value: String,
    private val key: String,
) : Validation() {

    override fun validate(): ValidationResult {
        val mutableErrorList = mutableListOf<ValidationError>()

        value.isRequired()?.let {
            mutableErrorList.add(it)
        }

        value.isPatternNotCorrect(
            pattern = RegexPattern.EMAIL.toRegex(),
            type = Res.string.email_address
        )?.let {
            mutableErrorList.add(it)
        }

        return ValidationResult(
            isValid = mutableErrorList.isEmpty(),
            errors = mutableErrorList,
            key = key
        )
    }
}

