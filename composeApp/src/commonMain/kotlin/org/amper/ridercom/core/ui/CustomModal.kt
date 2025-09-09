package org.amper.ridercom.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.close_label

@Composable
@Preview
private fun CustomModalPreview(){
    RiderComTheme {
        Box(
            modifier = Modifier.background(
                color = MaterialTheme.colorScheme.background
            )
        ){
            CustomModal(
                title = "Error",
                message = "ASDFASDFASDFASDFASDFASDFASD"
            )
        }
    }
}

@Composable
fun CustomModal(
    modifier: Modifier = Modifier,
    modalType: ModalType = ModalType.SUCCESS,
    title: String,
    message: String,
    onClose: () -> Unit = {}
) {
    Column (
        modifier = modifier.fillMaxWidth()
            .clip(RoundedCornerShape(spacing16dp))
            .background(
                color = modalType.color.copy(
                    alpha = 0.3F
                )
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(start = spacing16dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing8dp)
            ) {
                Icon(
                    imageVector = modalType.icon,
                    contentDescription = null,
                    tint = modalType.color
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = modalType.color
                    )
                )
            }
            IconButton(
                onClick = onClose,
            ){
                Icon(
                    imageVector = Icons.Default.Close,
                    tint = modalType.color,
                    contentDescription = stringResource(Res.string.close_label)
                )
            }
        }
        Text(
            modifier = Modifier.padding(horizontal = spacing16dp)
                .padding(bottom = spacing16dp),
            text = message,
            style = MaterialTheme.typography.bodyMedium.copy(
                color = modalType.color
            )
        )
    }
}

enum class ModalType(val color: Color, val icon: ImageVector) {
    ERROR(color = Color.Red, Icons.Default.ErrorOutline),
    SUCCESS(color = Color.Blue, Icons.Outlined.Info)
}