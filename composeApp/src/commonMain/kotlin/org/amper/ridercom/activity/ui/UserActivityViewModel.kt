package org.amper.ridercom.activity.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.activity.domain.model.Activity

class UserActivityViewModel: ViewModel() {

    private val _state = MutableStateFlow(ActivityState())
    val state = _state
        .onStart {
            getMyActivities()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    private fun getMyActivities() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }
            _state.update {
                it.copy(
                    activities = List(10) { Activity() },
                    isLoading = false
                )
            }
        }
    }
}