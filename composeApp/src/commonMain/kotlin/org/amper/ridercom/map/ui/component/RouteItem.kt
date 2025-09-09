package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.imageSample
import org.amper.ridercom.landing.ui.component.ProfileIcon
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun RouteItemPreview(){
    RiderComTheme {
        RouteItem()
    }
}

@Composable
fun RouteItem(
    modifier: Modifier = Modifier
) {
    ElevatedCard (
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        // Static map to show route
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4/2F)
                .background(
                    color = Color.LightGray
                )
        )
        // Route details
        Column(
            modifier = Modifier
                .padding(spacing8dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Palayan - Cabanatuan",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}