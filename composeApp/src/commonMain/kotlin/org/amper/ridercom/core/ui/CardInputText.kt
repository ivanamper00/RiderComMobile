package org.amper.ridercom.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun CardInputText(
    data: InputTextData,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = LocalTextStyle.current.copy(
        color = MaterialTheme.colorScheme.onBackground
    ),
){
    ElevatedCard(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.elevatedCardElevation(spacing8dp)
    ) {
        CustomTextField(
            data = data,
            textStyle = textStyle
        )
    }
}

@Composable
fun PasswordCardInputText(
    data: InputTextData,
    modifier: Modifier = Modifier,
    textStyle: TextStyle = LocalTextStyle.current.copy(
        color = MaterialTheme.colorScheme.onBackground
    ),
){
    var isVisible by remember { mutableStateOf(false) }

    CardInputText(
        modifier = modifier,
        data = data.copy(
            visualTransformation = if(isVisible) {
                data.visualTransformation
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = if(isVisible){
                Icons.Default.VisibilityOff
            } else {
                Icons.Default.Visibility
            },
            onTrailingIconClick = {
                isVisible = !isVisible
            }
        ),
        textStyle = textStyle
    )
}

data class InputTextData(
    val value: String = "",
    val label: String? = null,
    val placeholder: String? = null,
    val onChange: (String) -> Unit = {},
    val visualTransformation: VisualTransformation = VisualTransformation.None,
    val isEnabled: Boolean = true,
    val trailingIcon: ImageVector? = null,
    val onTrailingIconClick: () -> Unit = {},
    val keyboardType: KeyboardType = KeyboardOptions.Default.keyboardType,
    val hasError: Boolean = false,
    val isSingleLine: Boolean = true,
    val leadingIcon: ImageVector? = null,
)

@Preview
@Composable
private fun CardInputTextPreview(){
    RiderComTheme {
        CardInputText(
            data = InputTextData(
                value = "ivanamper00@gmail.com",
                label = "Email",
                placeholder = "Enter email address."
            )
        )
    }
}