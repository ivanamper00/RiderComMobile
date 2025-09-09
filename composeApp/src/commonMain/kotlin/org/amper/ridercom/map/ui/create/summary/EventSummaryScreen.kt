package org.amper.ridercom.map.ui.create.summary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.map.ui.component.ParticipantItem
import org.amper.ridercom.map.ui.component.SummaryDetailItem
import org.amper.ridercom.map.ui.component.SummaryTitleItem
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing1dp
import org.amper.ridercom.theme.spacing36dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun EventSummaryScreenPreview(){
    RiderComTheme {
        EventSummaryScreen()
    }
}

@Composable
fun EventSummaryScreen(
    modifier: Modifier = Modifier,
    onEditRoute: () -> Unit = {},
    onEditParticipant: () -> Unit = {},
) {
    LazyColumn (
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(spacing16dp)
    ) {

        //Route details
        item{
            SummaryTitleItem(
                text = "Route Details",
                isEditVisible = true,
                onEditClick = onEditRoute
            )

            ElevatedCard (
                modifier = Modifier
                    .padding(horizontal = spacing16dp)
                    .padding(bottom = spacing8dp)
                    .fillMaxWidth()
                    .aspectRatio(1F),
                colors = CardDefaults.cardColors(
                    containerColor = Color.LightGray
                )
            ) {

            }

            Column(
                modifier = Modifier
                    .padding(horizontal = spacing36dp)
                    .padding(bottom = spacing36dp),
                verticalArrangement = Arrangement.spacedBy(spacing8dp)
            ) {
                SummaryDetailItem(
                    label = "Start Date:",
                    description = "Dec. 25, 2025 @ 10:00AM"
                )
                HorizontalDivider(thickness = spacing1dp)
                SummaryDetailItem(
                    label = "Origin:",
                    description = "Palayan"
                )
                HorizontalDivider(thickness = spacing1dp)
                SummaryDetailItem(
                    label = "Destination:",
                    description = "Cabanatuan"
                )
                HorizontalDivider(thickness = spacing1dp)
                SummaryDetailItem(
                    label = "Checkpoints:",
                    description = "Checkpoint 1\nCheckpoint 2",
                    verticalAlignment = Alignment.Top
                )
            }
        }

        item {
            SummaryTitleItem(
                text = "Participants",
                isEditVisible = true,
                onEditClick = onEditParticipant
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = spacing36dp)
                    .padding(bottom = spacing36dp),
                verticalArrangement = Arrangement.spacedBy(spacing8dp)
            ) {
                SummaryDetailItem(
                    label = "Maximum Participants:",
                    description = "32"
                )
                HorizontalDivider(thickness = spacing1dp)
                SummaryDetailItem(
                    label = "Invitation Type:",
                    description = "Invite only"
                )
            }
        }
        item {
            FlowRow(
                maxItemsInEachRow = 2,
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                itemVerticalAlignment = Alignment.CenterVertically,
                verticalArrangement = Arrangement.spacedBy(spacing8dp)
            ) {
                (0..10).forEach { _ ->
                    ParticipantItem()
                }
            }
        }
    }
}