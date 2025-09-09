package org.amper.ridercom.landing.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImagePainter
import coil3.compose.rememberAsyncImagePainter
import org.amper.ridercom.theme.spacing36dp
import org.jetbrains.compose.resources.painterResource
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.man_avatar

@Composable
fun ProfileIcon(
    url: String = "",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    size: Dp = spacing36dp,
    isEnabled: Boolean = true
) {
    var isSuccess by remember { mutableStateOf(false) }
    val painter = rememberAsyncImagePainter(
        model = url,
        onSuccess = {
            println("AMPER - ${it.result.request.data}")
            val size = it.painter.intrinsicSize
            isSuccess = size.width > 1 && size.height > 1
        },
        onError = {
            println("AMPER - ${it.result.request.data}")
            it.result.throwable.printStackTrace()
            isSuccess = false
        },
    )

    Image(
        modifier = modifier
            .clickable(
                enabled = isEnabled,
                onClick = onClick
            )
            .size(size)
            .aspectRatio(1F)
            .clip(CircleShape),
        painter = if(isSuccess) {
            painter
        } else {
            painterResource(Res.drawable.man_avatar)
        },
        contentDescription = null,
        contentScale = ContentScale.Crop
    )
}