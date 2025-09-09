package org.amper.ridercom.map.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.amper.ridercom.map.domain.model.Checkpoint

@Composable
expect fun MapStaticData(
    checkpointMarker: List<Checkpoint>,
    encodedPolyLine: List<String>,
    modifier: Modifier = Modifier,
)