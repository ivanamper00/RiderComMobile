package org.amper.ridercom.home.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import org.amper.ridercom.core.ui.AppButtonSmall
import org.amper.ridercom.home.domain.model.RoomDetails
import org.amper.ridercom.map.domain.model.MarkerType
import org.amper.ridercom.map.ui.component.MapStaticData
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ActivityCardItem(
    modifier: Modifier = Modifier,
    room: RoomDetails,
){
    val venue = room.mapDetails?.checkPoints?.first { it.getType() == MarkerType.ORIGIN}?.name.orEmpty()
    val bodyTextStyle = MaterialTheme.typography.bodyMedium.copy(
        color = MaterialTheme.colorScheme.onBackground
    )
    ElevatedCard (
        modifier = modifier
            .aspectRatio(4/3F)
            .background(
                color = MaterialTheme.colorScheme.background
            )
            .fillMaxHeight(),
        elevation = CardDefaults.elevatedCardElevation(spacing8dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4 / 2F)
        ) {
            room.mapDetails?.let {
                MapStaticData(
                    checkpointMarker = it.checkPoints,
                    encodedPolyLine = listOf(),
                )
            }

            ElevatedCard(
                modifier = Modifier.padding(spacing16dp),
                elevation = CardDefaults.elevatedCardElevation(spacing8dp)
            ) {
                Text(
                    modifier = Modifier.padding(spacing8dp),
                    text = room.eventDate,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(spacing8dp)
        ) {
            Text(
                text = room.name,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = MaterialTheme.colorScheme.onBackground
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom
            ) {
                Column(
                    modifier = Modifier.weight(.7F)
                ) {
                    Text(
                        text = venue,
                        style = bodyTextStyle
                    )
                    Text(
                        text = room.eventMeetupTime,
                        style = bodyTextStyle
                    )
                    Spacer(modifier = Modifier.height(spacing8dp))
                    Text(
                        text = "${room.participantsCount} participants",
                        style = bodyTextStyle
                    )
                }
                Box(
                    modifier = Modifier.weight(.3F)
                ) {
                    AppButtonSmall(
                        modifier = Modifier.align(Alignment.CenterEnd),
                        onClick = {

                        },
                        text = "Join"
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun RoomItemPreview(){
    RiderComTheme {
        ActivityCardItem(
            room = RoomDetails(
                name = "Sample Room",
                eventMeetupTime = "9:00 am",
                eventDate = "Aug 25"
            )
        )
    }
}