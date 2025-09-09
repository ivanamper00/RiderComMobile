package org.amper.ridercom.home.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun ActivityFeedItemPreview() {
    RiderComTheme {
        ActivityFeedItem(
            modifier = Modifier.background(
                color = MaterialTheme.colorScheme.background
            )
        )
    }
}

@Composable
fun ActivityFeedItem(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .aspectRatio(4/3F)
                .background(
                    color = Color.LightGray
                )
        ) {

        }
        Text(
            modifier = Modifier.padding(horizontal = spacing8dp),
            text = "Palayan - Cabanatuan",
            style = MaterialTheme.typography.titleMedium
        )
        
    }
}