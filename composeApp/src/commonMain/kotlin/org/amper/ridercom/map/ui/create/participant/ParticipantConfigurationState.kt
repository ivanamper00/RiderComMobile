package org.amper.ridercom.map.ui.create.participant

import org.amper.ridercom.auth.domain.model.UserDetail

data class ParticipantConfigurationState(
    val searchResult: List<UserDetail> = emptyList(),
    val participants: List<UserDetail> = emptyList(),
    val maxParticipants: String = "",
)
