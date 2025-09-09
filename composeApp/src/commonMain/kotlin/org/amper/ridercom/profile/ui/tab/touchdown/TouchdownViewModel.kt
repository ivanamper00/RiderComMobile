package org.amper.ridercom.profile.ui.tab.touchdown

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.map.domain.model.LatLong

class TouchdownViewModel(
): ViewModel() {

    private val _state = MutableStateFlow(TouchdownState())
    val state = _state.onStart {
        getPlaces()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        _state.value
    )

    fun getPlaces() {
        viewModelScope.launch {

        }
    }
}