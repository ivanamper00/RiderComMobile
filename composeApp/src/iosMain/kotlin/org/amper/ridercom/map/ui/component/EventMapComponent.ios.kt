package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitViewController
import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.mapViewController

@Composable
actual fun EventMapComponent(
    modifier: Modifier,
    markers: List<Marker>,
    focusedMarker: Marker?,
    onRemoveMarkerFocus: () -> Unit,
    routeData: List<String>?
) {
    UIKitViewController(
        factory = mapViewController,
        modifier = Modifier.fillMaxSize(),
    )
}