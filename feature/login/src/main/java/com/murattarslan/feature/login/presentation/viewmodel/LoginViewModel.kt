package com.murattarslan.feature.login.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.murattarslan.core.common.base.BaseViewModel
import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.login.domain.entity.EmailException
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.murattarslan.feature.login.domain.entity.PasswordException
import com.murattarslan.feature.login.domain.usecase.LoginAsGuestUseCase
import com.murattarslan.feature.login.domain.usecase.LoginWithEmailAndPasswordUseCase
import com.murattarslan.feature.login.domain.usecase.LoginWithGoogleUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginWithEmailAndPasswordUseCase: LoginWithEmailAndPasswordUseCase,
    private val loginWithGoogleUseCase: LoginWithGoogleUseCase,
    private val loginAsGuestUseCase: LoginAsGuestUseCase
) : BaseViewModel<LoginState>() {

    override val _uiState = MutableStateFlow(LoginState())
    override val uiState: StateFlow<LoginState> = _uiState.asStateFlow()

    fun login(email: String, password: String) {
        executeLogin { loginWithEmailAndPasswordUseCase(email, password) }
    }

    fun googleLogin() {
        executeLogin(isGoogle = true) { loginWithGoogleUseCase("googleToken") }
    }

    fun guestLogin() {
        executeLogin(isGoogle = false) { loginAsGuestUseCase() }
    }

    private fun executeLogin(
        isGoogle: Boolean = false,
        call: suspend () -> Flow<Result<LoginEntity>>
    ) {
        viewModelScope.launch {
            updateLoadingState(isGoogle)

            call().catch { e -> handleFailure(e, isGoogle) }
                .collect { result ->
                    result.onSuccess { entity -> handleSuccess(entity, isGoogle) }
                    result.onFailure { e -> handleFailure(e, isGoogle) }
                }
        }
    }

    private fun handleSuccess(entity: LoginEntity, isGoogle: Boolean) {
        _uiState.update {
            if (isGoogle) it.copy(googleLoginStatus = UiState.Success(entity), isButtonEnabled = true)
            else it.copy(loginStatus = UiState.Success(entity), isButtonEnabled = true)
        }
    }

    private fun handleFailure(e: Throwable, isGoogle: Boolean) {
        _uiState.update { state ->
            state.copy(
                loginStatus = if (!isGoogle) UiState.Error(e.message ?: "Hata") else state.loginStatus,
                googleLoginStatus = if (isGoogle) UiState.Error(e.message ?: "Hata") else state.googleLoginStatus,
                isButtonEnabled = true,
                emailError = if (isGoogle) null else (e as? EmailException)?.message,
                passwordError = if (isGoogle) null else (e as? PasswordException)?.message
            )
        }
    }

    private fun updateLoadingState(isGoogle: Boolean) {
        _uiState.update { state ->
            state.copy(
                loginStatus = if (!isGoogle) UiState.Loading else state.loginStatus,
                googleLoginStatus = if (isGoogle) UiState.Loading else state.googleLoginStatus,
                isButtonEnabled = false,
                emailError = null,
                passwordError = null
            )
        }
    }

    fun forgotPassword() {
        // Şifremi unuttum işlemleri burada yapılabilir
    }
}
