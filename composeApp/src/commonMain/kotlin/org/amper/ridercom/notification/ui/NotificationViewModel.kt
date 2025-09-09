package org.amper.ridercom.notification.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotificationViewModel: ViewModel() {

    private val _state = MutableStateFlow(NotificationState())
    val state = _state
        .onStart {
            loadNotifications()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )


    fun onAction(action: NotificationAction){
        when(action){
            else -> {}
        }
    }


    private fun loadNotifications() {
        viewModelScope.launch {

        }
    }
}