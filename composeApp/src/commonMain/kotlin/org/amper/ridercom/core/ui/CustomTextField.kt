package org.amper.ridercom.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle

@Composable
fun CustomTextField(
    data: InputTextData,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = LocalTextStyle.current,
    shape: Shape = TextFieldDefaults.shape
) {
    with(data){
        TextField(
            modifier = modifier.fillMaxWidth(),
            value = value,
            onValueChange = onChange,
            textStyle = textStyle,
            label = label?.let {
                {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = textStyle.color
                        )
                    )
                }
            },
            placeholder = placeholder?.let {
                {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = textStyle.color
                        )
                    )
                }
            },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Red,
                errorTextColor = Color.Red,
                errorLabelColor = Color.Red,
                cursorColor = Color.Black,
                disabledTextColor = textStyle.color,
            ),
            visualTransformation = visualTransformation,
            enabled = isEnabled,
            trailingIcon = trailingIcon?.let { icon ->
                {
                    IconButton(
                        onClick = onTrailingIconClick
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null
                        )
                    }
                }
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = keyboardType,
            ),
            isError = hasError,
            singleLine = isSingleLine,
            leadingIcon = leadingIcon?.let {
                {
                    Icon(
                        imageVector = it,
                        contentDescription = null,
                        tint = textStyle.color
                    )
                }
            },
            shape = shape,
        )
    }
}