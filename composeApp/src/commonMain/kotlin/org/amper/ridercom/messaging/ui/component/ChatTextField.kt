package org.amper.ridercom.messaging.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.input.ImeAction
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.add_attachment_label
import ridercom.composeapp.generated.resources.add_photos_label
import ridercom.composeapp.generated.resources.open_camera_label
import ridercom.composeapp.generated.resources.send_message_label

@Composable
fun ChatTextField(
    modifier: Modifier = Modifier,
    value: String = "",
    onValueChange: (String) -> Unit = {},
    onSend: () -> Unit = {},
    onAddPhoto: () -> Unit = {},
    onOpenCamera: () -> Unit = {}
){
    var addIsOpen by remember { mutableStateOf(false) }
    val textStyle = MaterialTheme.typography.bodyMedium.copy(
        color = MaterialTheme.colorScheme.onBackground
    )
    val animatedAngle: Float by animateFloatAsState(if (addIsOpen) 45f else 0f)
    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        AnimatedVisibility(addIsOpen){
            Row(
                modifier = Modifier
                    .padding(spacing8dp)
                    .clip(RoundedCornerShape(
                        topStart = spacing8dp,
                        topEnd = spacing8dp,
                        bottomEnd = spacing8dp
                    ))
                    .background(MaterialTheme.colorScheme.surface),
                horizontalArrangement = Arrangement.spacedBy(spacing8dp)
            ) {
                IconButton(
                    onClick = onAddPhoto
                ){
                    Icon(
                        imageVector = Icons.Default.AttachFile,
                        contentDescription = stringResource(Res.string.add_photos_label),
                        tint = MaterialTheme.colorScheme.background
                    )
                }
                IconButton(
                    onClick = onOpenCamera
                ){
                    Icon(
                        imageVector = Icons.Filled.PhotoCamera,
                        contentDescription = stringResource(Res.string.open_camera_label),
                        tint = MaterialTheme.colorScheme.background
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = value,
                onValueChange = onValueChange,
                placeholder = {
                    Text(
                        text = "Say hello...",
                        style = textStyle
                    )
                },
                textStyle = textStyle,
                leadingIcon = {
                    IconButton(
                        onClick = {
                            addIsOpen = !addIsOpen
                        }
                    ){
                        Icon(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface)
                                .graphicsLayer {
                                    rotationZ = animatedAngle
                                },
                            imageVector = Icons.Default.Add,
                            contentDescription = stringResource(Res.string.add_attachment_label),
                            tint = MaterialTheme.colorScheme.background
                        )
                    }
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            onSend()
                        }
                    ){
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.Send,
                            contentDescription = stringResource(Res.string.send_message_label)
                        )
                    }
                },
                shape = RectangleShape,
                keyboardActions = KeyboardActions {
                    onSend()
                },
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Send
                ),
                maxLines = 2
            )
        }
    }
}

@Preview
@Composable
private fun ChatTextFieldPreview(){
    RiderComTheme {
        ChatTextField()
    }
}