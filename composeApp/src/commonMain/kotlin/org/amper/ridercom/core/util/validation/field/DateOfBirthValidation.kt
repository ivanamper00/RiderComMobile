package org.amper.ridercom.core.util.validation.field

import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDate
import org.amper.ridercom.core.util.extension.toDate
import org.amper.ridercom.core.util.validation.Validation
import org.amper.ridercom.core.util.validation.ValidationError
import org.amper.ridercom.core.util.validation.ValidationResult

class DateOfBirthValidation(
    private val value: LocalDate?,
    private val key: String
) : Validation() {
    private val dateNow = Clock.System.now().toEpochMilliseconds().toDate()
    private val validAgeRange = 18 .. 100

    override fun validate(): ValidationResult {
        val mutableErrorList = mutableListOf<ValidationError>()

        value.isRequired()?.let {
            mutableErrorList.add(it)
        }

        value?.isValidAge(dateNow, validAgeRange)?.let {
            mutableErrorList.add(it)
        }

        return ValidationResult(
            key = key,
            errors = mutableErrorList,
            isValid = mutableErrorList.isEmpty()
        )
    }
}