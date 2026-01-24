package com.murattarslan.feature.home.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.murattarslan.core.common.BaseViewModel
import com.murattarslan.core.common.UiState
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.home.domain.usecase.HealthCheckUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val healthCheckUseCase: HealthCheckUseCase
) : BaseViewModel<HomeUiState>() {

    override val _uiState: MutableStateFlow<HomeUiState> = MutableStateFlow(HomeUiState())
    override val uiState: StateFlow<HomeUiState> = _uiState.stateIn(
        viewModelScope, SharingStarted.Eagerly,
        HomeUiState()
    )

    init {
        _uiState.update { it.copy(healthStatus = UiState.Idle) }
        loadAllData()
    }

    fun loadAllData() {
        checkServerHealth()
    }

    /**
     * Servis sağlığını kontrol eder ve sadece ilgili state parçasını günceller.
     */
    fun checkServerHealth() {
        viewModelScope.launch(Dispatchers.IO) {
            _uiState.update { it.copy(healthStatus = UiState.Loading) }

            healthCheckUseCase()
                .catch { e -> _uiState.update { it.copy(healthStatus = UiState.Error(e.message ?: "Hata")) } }
                .collect { result ->
                    result.onSuccess { entity ->
                        _uiState.update { it.copy(healthStatus = UiState.Success(entity)) }
                    }
                    result.onFailure { error ->
                        _uiState.update { it.copy(healthStatus = UiState.Error(error.message ?: "Hata")) }
                    }
                }
        }
    }

}