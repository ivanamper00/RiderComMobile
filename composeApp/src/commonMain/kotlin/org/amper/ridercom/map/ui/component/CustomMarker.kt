package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing36dp
import org.amper.ridercom.theme.spacing4dp

@Composable
fun CustomMarker(
    imageVector: ImageVector,
    contentDescription: String? = null,
    tint: Color = MaterialTheme.colorScheme.onSurface
) {
    Box (
        modifier = Modifier
            .size(spacing36dp)
            .clip(RoundedCornerShape(spacing24dp, spacing24dp, spacing24dp, 0.dp))
            .background(
                MaterialTheme.colorScheme.surface
            )
            .padding(spacing4dp),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.fillMaxSize(),
            imageVector = imageVector,
            contentDescription = contentDescription,
            tint = tint
        )
    }
}