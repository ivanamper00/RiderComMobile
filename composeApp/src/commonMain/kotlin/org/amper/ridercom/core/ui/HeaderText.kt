package org.amper.ridercom.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.font.fontSize24
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun HeaderText(
    modifier: Modifier = Modifier,
    text: String,
){
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.titleLarge
    )
}

@Composable
@Preview
private fun HeaderTextPreview(){
    RiderComTheme {
        HeaderText(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                color = Color.White
            ),
            text = "Sample header"
        )
    }
}