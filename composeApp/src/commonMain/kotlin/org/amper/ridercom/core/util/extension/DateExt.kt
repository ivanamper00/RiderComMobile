package org.amper.ridercom.core.util.extension

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.format
import kotlinx.datetime.format.FormatStringsInDatetimeFormats
import kotlinx.datetime.format.byUnicodePattern
import org.amper.ridercom.core.util.DateConstants.MONTH_DATE_YEAR_SLASHED

@OptIn(FormatStringsInDatetimeFormats::class)
fun LocalDate.toStrDate(pattern: String = MONTH_DATE_YEAR_SLASHED) : String {
    return this.format(LocalDate.Format {
        byUnicodePattern(pattern)
    })
}

fun LocalDate.toMillis(timeZone: TimeZone = TimeZone.currentSystemDefault()): Long {
    return this.atStartOfDayIn(timeZone).toEpochMilliseconds()
}