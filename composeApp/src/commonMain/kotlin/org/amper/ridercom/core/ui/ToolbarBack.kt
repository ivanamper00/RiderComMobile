package org.amper.ridercom.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.back

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolbarBack(
    modifier: Modifier = Modifier,
    onBackClick: (() -> Unit)? = null,
    backToPageLabel: String = "",
    backTintColor: Color = LocalContentColor.current,
    containerColor: Color = Color.Transparent,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable () -> Unit = {},
){
    TopAppBar(
        modifier = modifier,
        navigationIcon = {
            Row (
                verticalAlignment = Alignment.CenterVertically
            ) {
                onBackClick?.let {
                    IconButton(
                        onClick = it
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(Res.string.back),
                            tint = backTintColor
                        )
                    }
                }
                Text(
                    text = backToPageLabel,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = backTintColor
                    )
                )
            }
        },
        title = content,
        colors = TopAppBarDefaults.topAppBarColors().copy(
            containerColor = containerColor,
        ),
        actions = actions
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
private fun ToolBarBackPreview(){
    RiderComTheme {
        ToolbarBack(
            modifier = Modifier.background(
                color = MaterialTheme.colorScheme.onSurface
            ),
            onBackClick = {

            },
            backToPageLabel = "Sample"
        )
    }
}