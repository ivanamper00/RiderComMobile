package org.amper.ridercom.map.domain

import org.amper.ridercom.map.domain.model.LatLong
import org.amper.ridercom.map.domain.model.MarkerType

interface Marker {

    val location: LatLong
    val name: String
    fun getMarkerHue(): Float
    fun getType(): MarkerType
}