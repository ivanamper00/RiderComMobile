package org.amper.ridercom.profile.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun IconLabel(
    modifier: Modifier = Modifier,
    imageVector: ImageVector,
    label: String,
    contentColor: Color = MaterialTheme.colorScheme.onBackground,
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = contentColor
        )
        Text(
            text = label,
            style = LocalTextStyle.current.copy(
                color = contentColor
            )
        )
    }
}