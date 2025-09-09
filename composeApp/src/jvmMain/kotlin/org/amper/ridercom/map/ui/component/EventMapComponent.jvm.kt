package org.amper.ridercom.map.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.amper.ridercom.map.domain.Marker

@Composable
actual fun EventMapComponent(
    modifier: Modifier,
    markers: List<Marker>,
    focusedMarker: Marker?,
    onRemoveMarkerFocus: () -> Unit,
    routeData: List<String>?
) {
}