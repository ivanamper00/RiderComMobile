package org.amper.ridercom.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun AppButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit = {},
    isEnabled: Boolean = true,
    shape: Shape = RoundedCornerShape(8.dp),
    style: TextStyle = MaterialTheme.typography.bodyMedium.copy(
        fontWeight = FontWeight.Bold
    )
){
    Button(
        modifier = modifier,
        onClick = onClick,
        enabled = isEnabled,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surface,
        )
    ) {
        Text(
            modifier = Modifier.padding(6.dp),
            text = text,
            textAlign = TextAlign.Center,
            style = style,
            maxLines = 1
        )
    }
}


@Composable
fun AppButtonSmall(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit = {},
    isEnabled: Boolean = true,
    shape: Shape = RoundedCornerShape(8.dp),
    style: TextStyle = MaterialTheme.typography.bodySmall.copy(
        fontWeight = FontWeight.Bold
    )
){
    AppButton(
        modifier = modifier,
        text = text,
        onClick = onClick,
        isEnabled = isEnabled,
        shape = shape,
        style = style
    )
}


@Preview
@Composable
fun AppButtonPreview(){
    RiderComTheme {
        AppButton(
            text = "Button"
        )
    }
}

@Preview
@Composable
fun AppButtonSmallPreview(){
    RiderComTheme {
        AppButtonSmall(
            text = "Button"
        )
    }
}