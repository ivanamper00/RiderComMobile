package org.amper.ridercom.profile.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.app.data.local.AppKeys
import org.amper.ridercom.app.domain.local.AppPreferenceRepository
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.util.DistanceMeasurement
import org.amper.ridercom.core.util.JsonSerializer
import org.amper.ridercom.profile.domain.model.Distance
import org.amper.ridercom.profile.domain.model.Profile

class ProfileViewModel(
    private val appPreferenceRepo: AppPreferenceRepository
): ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.onStart {
        getProfile()
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        _state.value
    )

    fun getProfile() {
        viewModelScope.launch {
            appPreferenceRepo.get(AppKeys.USER)
                .map {
                    it?.let { user -> JsonSerializer.toObject<UserDetail>(user) }
                }.collectLatest {user ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            profile = Profile (
                                profilePic = user?.profilePic,
                                firstName = user?.firstName,
                                lastName = user?.lastName,
                                address = user?.address,
                                username = user?.username,
                                contactNumber = user?.contactNumber,
                                distance = Distance(
                                    total = 12235,
                                    unit = DistanceMeasurement.Metric
                                ),
                                rating = 4.7F,
                                destinationCount = 30,
                            )
                        )
                    }
                }
        }
    }

    fun onAction(action: ProfileAction){
        when(action){
            is ProfileAction.Logout -> logout()
        }
    }


    private fun logout() {
        _state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            appPreferenceRepo.clear(AppKeys.USER)
            appPreferenceRepo.clear(AppKeys.USER_TOKEN)
            _state.update {
                it.copy(
                    isLoggedOut = true,
                    isLoading = false
                )
            }
        }
    }
}

