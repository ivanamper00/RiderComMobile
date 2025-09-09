package org.amper.ridercom.map.ui.component.marker

import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.google.maps.android.compose.GoogleMapComposable
import com.google.maps.android.compose.MarkerComposable
import com.google.maps.android.compose.rememberUpdatedMarkerState
import org.amper.ridercom.map.domain.model.MemberMarker
import org.amper.ridercom.map.ui.component.CustomMarker
import org.amper.ridercom.map.domain.config.MapConfig
import org.amper.ridercom.map.ui.toLatLng

@Composable
@GoogleMapComposable
fun MemberMarkerItem(
    marker: MemberMarker,
    isFocused: Boolean = false,
    onInfoWindowClose: () -> Unit = {},
){
    val markerState = rememberUpdatedMarkerState(
        marker.location.toLatLng()
    )

    if(isFocused){
        markerState.showInfoWindow()
    }

    MarkerComposable(
        state = markerState,
        title = marker.name,
        anchor = Offset(0.5f, 1f),
        onInfoWindowClose = {
            onInfoWindowClose()
        },

    ) {
        CustomMarker(
            imageVector = MapConfig.memberMarkerIcon,
            contentDescription = marker.member.memberName,
            tint = Color.hsv(marker.member.memberColorHue, 1f, 1f)
        )
    }
}