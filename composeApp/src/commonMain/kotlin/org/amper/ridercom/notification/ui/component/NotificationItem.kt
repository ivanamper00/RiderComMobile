package org.amper.ridercom.notification.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import org.amper.ridercom.core.ui.DefaultSpacer
import org.amper.ridercom.notification.domain.model.Notification
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.sample_room_pic


@Composable
fun NotificationItem(
    modifier: Modifier = Modifier,
    notification: Notification,
){
    Row(
        modifier = modifier
            .height(IntrinsicSize.Max)
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surface.copy(
                    alpha = if (notification.isViewed) 0F else 0.1F
                )
            )
            .padding(horizontal = spacing16dp),
        horizontalArrangement = Arrangement.spacedBy(spacing8dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth(0.25F)
                .aspectRatio(1F)
                .clip(RoundedCornerShape(spacing8dp)),
            painter = painterResource(Res.drawable.sample_room_pic),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .height(IntrinsicSize.Min)
                .weight(1f)
                .padding(vertical = spacing8dp),
            verticalArrangement = Arrangement.spacedBy(spacing16dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    append("You are invited by the organizer of")
                    withStyle(
                        style = SpanStyle(fontWeight = FontWeight.Bold)
                    ) {
                        append(" \"North Loop\" ")
                    }
                    append("to join their event.")
                },
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = listOf(
                    "Sept 23",
                    "Palayan City"
                ).joinToString(" • "),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
@Preview
private fun NotificationItemPreview(){
    RiderComTheme {
        NotificationItem(
            modifier = Modifier.fillMaxWidth().background(Color.White),
            notification = Notification(
                route = "Sample"
            )
        )
    }
}