package org.amper.ridercom.landing.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.app.data.local.AppKeys
import org.amper.ridercom.app.domain.local.AppPreferenceRepository
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.util.JsonSerializer

class LandingViewModel(
    private val appPrefRepo: AppPreferenceRepository
): ViewModel() {

    private val _state = MutableStateFlow(LandingState())
    val state: StateFlow<LandingState> = _state
        .onStart {
            getProfilePic()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _state.value
        )

    private fun getProfilePic(){
        viewModelScope.launch {
            appPrefRepo.get(AppKeys.USER).map {
                it?.let { json ->
                    JsonSerializer.toObject<UserDetail>(json)
                }
            }.collectLatest { user ->
                _state.update {
                    it.copy(
                        profileUrl = user?.profilePic.orEmpty()
                    )
                }
            }
        }
    }
}