package org.amper.ridercom.core.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun DatePickerTextField(
    data: InputTextData,
    onDateSelection: () -> Unit = {},
) {
    CardInputText(
        data = InputTextData(
            value = data.value,
            label = data.label,
            trailingIcon = Icons.Default.CalendarMonth,
            onTrailingIconClick = onDateSelection,
            onChange = data.onChange,
            keyboardType = KeyboardType.Number,
            hasError = data.hasError
        ),
    )
}