package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import org.amper.ridercom.imageSample
import org.amper.ridercom.landing.ui.component.ProfileIcon
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.noSpacing
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun ParticipantItemPreview(){
    RiderComTheme {
        ParticipantItem()
    }
}

@Composable
fun ParticipantItem(
    modifier: Modifier = Modifier,
    hasTrailingIcon: Boolean = false,
    onTrailingIconClick: () -> Unit = {},
    trailingIcon: ImageVector = Icons.Default.Close
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing8dp)
    ) {
        ProfileIcon(
            url = imageSample,
            isEnabled = false
        )
        Text(
            text = "@ivanamper00",
            style = MaterialTheme.typography.bodyLarge.copy(
                color = MaterialTheme.colorScheme.onBackground
            )
        )
        if(hasTrailingIcon){
            Spacer(
                modifier = modifier.weight(1F)
                    .height(noSpacing)
            )
            IconButton(
                onClick = onTrailingIconClick
            ){
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = null
                )
            }
        }
    }
}