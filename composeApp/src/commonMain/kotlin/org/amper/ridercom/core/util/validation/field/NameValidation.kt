package org.amper.ridercom.core.util.validation.field

import org.amper.ridercom.core.util.validation.Validation
import org.amper.ridercom.core.util.validation.ValidationError
import org.amper.ridercom.core.util.validation.ValidationResult

class NameValidation(
    private val value: String,
    private val key: String,
    private val range: IntRange = NAME_RANGE
) : Validation() {

    companion object {
        private val NAME_RANGE = 3 .. 100
    }

    override fun validate(): ValidationResult {
        val mutableErrorList = mutableListOf<ValidationError>()

        value.isRequired()?.let {
            mutableErrorList.add(it)
        }

        value.isCharRangeMet(range)?.let {
            mutableErrorList.add(it)
        }

        return ValidationResult(
            isValid = mutableErrorList.isEmpty(),
            errors = mutableErrorList,
            key = key
        )
    }
}

