package org.amper.ridercom.map.ui.create

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.amper.ridercom.map.ui.create.participant.ParticipantConfigurationState

class CreateActivityViewModel: ViewModel() {

    private val _state = MutableStateFlow(CreateActivityState())
    val state = _state.asStateFlow()

    private val _participantState = MutableStateFlow(ParticipantConfigurationState())
    val participantState = _participantState.asStateFlow()

    fun onAction(action: CreateActivityAction){
        when(action){
            CreateActivityAction.OnRouteCreationComplete -> {}
            is CreateActivityAction.OnSearchRoute -> {}
            CreateActivityAction.OnCreationSubmit -> {}
            is CreateActivityAction.OnRemoveParticipant -> {}
            is CreateActivityAction.OnSearchParticipant -> {}
        }
    }
}