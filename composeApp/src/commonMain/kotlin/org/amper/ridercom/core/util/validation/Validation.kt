package org.amper.ridercom.core.util.validation

import kotlinx.datetime.LocalDate
import kotlinx.datetime.minus
import org.jetbrains.compose.resources.StringResource

abstract class Validation {
    abstract fun validate(): ValidationResult

    inline fun <reified T> T?.isRequired(): ValidationError? {
        return if(this == null || (this is String && this.trim().isEmpty())){
            ValidationError.Required
        } else null
    }

    fun String.isPatternNotCorrect(pattern: Regex, type: StringResource): ValidationError? {
        return if (pattern.matches(this).not()) {
            ValidationError.InvalidFormat(type)
        } else null
    }

    fun String.isCharRangeMet(range: IntRange) : ValidationError? {
        return if(this.trim().length !in range){
            ValidationError.CharLengthNotMet(range)
        } else null
    }

    fun LocalDate.isValidAge(currentDate: LocalDate, validAgeRange: IntRange): ValidationError? {
        return if(currentDate.minus(this).years !in validAgeRange){
            ValidationError.AgeNotMet(validAgeRange)
        } else null
    }

    fun String.isValidPassword(): ValidationError? {
        return when{
            this.any { it.isLowerCase() }.not() -> {
                println("Password Error: atleast 1 lower case")
                ValidationError.PasswordNotValid
            }
            this.any { it.isUpperCase() }.not() -> {
                println("Password Error: atleast 1 upper case")
                ValidationError.PasswordNotValid
            }
            this.any { it.isDigit() }.not() -> {
                println("Password Error: atleast 1 digit")
                ValidationError.PasswordNotValid
            }
            this.any { it.isLetterOrDigit().not() } -> {
                println("Password Error: atleast 1 symbol")
                ValidationError.PasswordNotValid
            }
            else -> null
        }
    }

    fun String.isSamePasswords(password: String): ValidationError? {
        return if(this != password) {
            ValidationError.PasswordsNotMatched
        } else null
    }

}

data class ValidationResult(
    val key: String = "",
    val isValid: Boolean = true,
    val errors: List<ValidationError> = emptyList()
)