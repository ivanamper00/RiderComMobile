package org.amper.ridercom.map.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.amper.ridercom.map.domain.Marker

@Composable
expect fun EventMapComponent(
    modifier: Modifier = Modifier,
    markers: List<Marker>,
    focusedMarker: Marker? = null,
    onRemoveMarkerFocus: () -> Unit = {},
    routeData: List<String>? = null
)

