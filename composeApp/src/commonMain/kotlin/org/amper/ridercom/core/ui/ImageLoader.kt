package org.amper.ridercom.core.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import coil3.compose.rememberAsyncImagePainter
import org.amper.ridercom.imageSample2
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.broken_image

@Composable
fun ImageLoader(
    url: String = "",
    modifier: Modifier = Modifier,
    fallback: Painter = painterResource(Res.drawable.broken_image),
    onLoadingContent: @Composable () -> Unit = {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
) {
    var isSuccess by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }
    val painter = rememberAsyncImagePainter(
        model = url,
        onSuccess = {
            val size = it.painter.intrinsicSize
            isSuccess = size.width > 1 && size.height > 1
            isLoading = false
        },
        onError = {
            it.result.throwable.printStackTrace()
            println(url)
            println(it.result.request.data)
            isSuccess = false
            isLoading = false
        }
    )

    if(isLoading){
        onLoadingContent()
    } else {
        Image(
            modifier = modifier,
            painter = if(isSuccess) {
                painter
            } else {
                fallback
            },
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
    }

}

@Composable
@Preview
private fun ImageLoaderPreview(){
    RiderComTheme {
        ImageLoader(
            modifier = Modifier.fillMaxWidth(1F)
                .aspectRatio(1F),
            url = imageSample2
        )
    }
}