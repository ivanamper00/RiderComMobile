package org.amper.ridercom.splash.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.amper.ridercom.app.data.local.AppKeys
import org.amper.ridercom.app.domain.local.AppPreferenceRepository

class SplashViewModel(
    private val appPreferenceRepository: AppPreferenceRepository,
): ViewModel() {

    private val _splashState = MutableStateFlow(SplashState())
    val splashState = _splashState
        .onStart {
            checkUserIsAuthenticated()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _splashState.value
        )

    fun checkUserIsAuthenticated() {
        _splashState.update {
            it.copy(
                isLoading = true,
            )
        }
        viewModelScope.launch {
            appPreferenceRepository.get(AppKeys.USER_TOKEN)
                .collectLatest { token ->
                    _splashState.update {
                        it.copy(
                            isLoading = false,
                            isAuthenticated = token.isNullOrEmpty().not()
                        )
                    }
                }
        }
    }
}