package com.murattarslan.feature.settings.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.settings.domain.usecase.DarkModeChangeUseCase
import com.murattarslan.feature.settings.domain.usecase.DarkModeUseCase
import com.murattarslan.feature.settings.domain.usecase.LogoutUseCase
import com.murattarslan.feature.settings.domain.usecase.NotificationEnabledChangeUseCase
import com.murattarslan.feature.settings.domain.usecase.NotificationEnabledUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val darkModeUseCase: DarkModeUseCase,
    private val darkModeChangeUseCase: DarkModeChangeUseCase,
    private val notificationEnabledUseCase: NotificationEnabledUseCase,
    private val notificationEnabledChangeUseCase: NotificationEnabledChangeUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _darkMode = MutableStateFlow(false)
    val darkMode: StateFlow<Boolean> = _darkMode.asStateFlow()

    private val _notificationEnabled = MutableStateFlow(false)
    val notificationEnabled: StateFlow<Boolean> = _notificationEnabled.asStateFlow()

    private val _logoutState: MutableStateFlow<UiState<Boolean>> = MutableStateFlow(UiState.Idle)
    val logoutState: StateFlow<UiState<Boolean>> = _logoutState.asStateFlow()

    init {
        initApp()
    }

    private fun initApp() {
        viewModelScope.launch {
            darkModeUseCase().collect { result ->
                result.onSuccess {
                    _darkMode.emit(it)
                }
            }
            notificationEnabledUseCase().collect { result ->
                result.onSuccess {
                    _notificationEnabled.emit(it)
                }
            }
        }
    }

    fun toggleDarkMode() {
        viewModelScope.launch {
            val newValue = !_darkMode.value
            darkModeChangeUseCase(newValue)
        }
    }

    fun toggleNotificationEnabled() {
        viewModelScope.launch {
            val newValue = !_notificationEnabled.value
            notificationEnabledChangeUseCase(newValue)
        }
    }

    fun logout() {
        viewModelScope.launch {
            delay(4000)
            logoutUseCase().catch { e ->
                _logoutState.emit(UiState.Error(e.message ?: "Hata"))
            }.collect { result ->
                result.onSuccess {
                    _logoutState.emit(UiState.Success(it))
                }
                result.onFailure { e ->
                    _logoutState.emit(UiState.Error(e.message ?: "Hata"))
                }
            }
        }
    }
}