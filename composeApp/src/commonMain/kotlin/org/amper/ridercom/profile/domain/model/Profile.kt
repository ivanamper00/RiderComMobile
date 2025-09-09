package org.amper.ridercom.profile.domain.model

import org.amper.ridercom.core.util.DistanceMeasurement

data class Profile(
    val profilePic: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val address: String? = null,
    val distance: Distance = Distance(),
    val title: String? = null,
    val username: String? = null,
    val contactNumber: String? = null,
    val rating: Float = 0F,
    val destinationCount: Int = 0,
)

data class Distance(
    val total: Int = 0,
    val unit: DistanceMeasurement = DistanceMeasurement.Metric
)
