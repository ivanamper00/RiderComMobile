package org.amper.ridercom.home.domain.model

data class RoomDetails(
    val roomId: Long = 0,
    val name: String = "",
    val mapDetails: MapDetails? = null,
    val participantsCount: Int = 0,
    val eventMeetupTime: String = "",
    val eventDate: String = "",
)
