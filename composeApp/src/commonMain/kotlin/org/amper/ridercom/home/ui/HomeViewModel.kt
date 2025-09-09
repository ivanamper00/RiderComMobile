package org.amper.ridercom.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
): ViewModel() {


    private val _state = MutableStateFlow(HomeState())
    val state = _state.onStart {
        getRooms()
        getRecommendedPlaces()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        _state.value
    )

    private fun getRooms(){

    }

    private fun getRecommendedPlaces(){

    }
}