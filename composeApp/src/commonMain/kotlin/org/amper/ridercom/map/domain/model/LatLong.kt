package org.amper.ridercom.map.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class LatLong(
    val latitude: Double = 0.00,
    val longitude: Double = 0.00,
)
