package org.amper.ridercom.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun LoadingView(
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.circularColor,
    shouldShow: Boolean = true,
){
    if(shouldShow){
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = color
            )
        }
    }
}

@Composable
@Preview
fun LoadingViewPreview(){
    RiderComTheme {
        LoadingView(
            modifier = Modifier.fillMaxSize(),
            shouldShow = true
        )
    }
}