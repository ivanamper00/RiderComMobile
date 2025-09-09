package org.amper.ridercom.messaging.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MessageContainer(
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    content: @Composable BoxScope.() -> Unit = {},
){
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(
                topEnd = spacing8dp,
                bottomStart = spacing8dp,
                bottomEnd = spacing8dp
            ))
            .background(backgroundColor),
        content = content
    )
}

@Preview
@Composable
fun MessageContainerTextPreview(){
    RiderComTheme {
        MessageContainer(
            modifier = Modifier.height(100.dp)

        )
    }
}
@Preview
@Composable
fun MessageContainerTextSenderPreview(){
    RiderComTheme {
        MessageContainer(
            modifier = Modifier.height(100.dp)
        )
    }
}