package org.amper.ridercom.core.util.extension

import kotlinx.datetime.LocalDate
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import org.amper.ridercom.core.util.DateConstants.MONTH_DATE_YEAR_SLASHED

@OptIn(FormatStringsInDatetimeFormats::class)
fun String.toDate(pattern: String = MONTH_DATE_YEAR_SLASHED): LocalDate {
    val formatter = LocalDate.Format {
        byUnicodePattern(pattern)
    }
    return LocalDate.parse(this, formatter)
}