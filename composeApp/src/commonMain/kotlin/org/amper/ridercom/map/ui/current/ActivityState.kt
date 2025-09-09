package org.amper.ridercom.map.ui.current

import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.map.domain.model.MemberMarker

data class ActivityState(
    val members: List<MemberMarker> = emptyList(),
    val markers: List<Marker> = emptyList(),
    val routeEncodedLine: List<String>? = null
)
