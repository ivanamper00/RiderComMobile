package org.amper.ridercom.activity.domain.model

import kotlinx.datetime.LocalDateTime
import org.amper.ridercom.home.domain.model.MapDetails
import org.amper.ridercom.map.domain.model.Member
import org.amper.ridercom.map.domain.model.InvitationType

data class Activity(
    val id: Long? = null,
    val date: LocalDateTime? = null,
    val mapDetails: MapDetails? = null,
    val member: List<Member>? = null,
    val maxParticipant: Int? = null,
    val invitationType: InvitationType? = null,
)
