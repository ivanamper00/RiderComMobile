package org.amper.ridercom.map.domain.model

import org.amper.ridercom.map.domain.Marker

data class MemberMarker(
    val member: Member,
    override val location: LatLong = LatLong(),
): Marker {

    override val name get() = member.memberName

    override fun getMarkerHue(): Float = member.memberColorHue

    override fun getType(): MarkerType = MarkerType.MEMBER
}
