package com.murattarslan.feature.login.presentation.viewmodel

import androidx.lifecycle.viewModelScope
import com.murattarslan.core.common.base.BaseViewModel
import com.murattarslan.feature.login.domain.entity.EmailException
import com.murattarslan.feature.login.domain.entity.LastnameException
import com.murattarslan.feature.login.domain.entity.NameException
import com.murattarslan.feature.login.domain.entity.PasswordAgainException
import com.murattarslan.feature.login.domain.entity.PasswordException
import com.murattarslan.feature.login.domain.entity.UsernameException
import com.murattarslan.feature.login.domain.usecase.RegisterUseCase
import com.murattarslan.feature.login.domain.usecase.UsernameCheckUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val usernameCheckUseCase: UsernameCheckUseCase
) : BaseViewModel<RegisterState>() {

    override val _uiState = MutableStateFlow(RegisterState())
    override val uiState: StateFlow<RegisterState> = _uiState.asStateFlow()

    /**
     * Kullanıcı kayıt işlemini başlatır.
     * @param inviteCode Deeplink üzerinden gelen kampanya veya davet kodu.
     */
    fun register(
        email: String,
        name: String,
        lastname: String,
        username: String,
        password: String,
        passwordAgain: String,
        inviteCode: String?
    ) {
        viewModelScope.launch {
            // Loading durumuna çek ve hataları temizle
            updateState {
                it.copy(
                    isLoading = true,
                    nameError = null,
                    lastnameError = null,
                    usernameError = null,
                    emailError = null,
                    passwordError = null,
                    passwordAgainError = null,
                    generalError = null
                )
            }

            registerUseCase(email, name, lastname, username, password, passwordAgain, inviteCode)
                .catch { e ->
                    handleFailure(e)
                }
                .collect { result ->
                    result.onSuccess {
                        handleSuccess()
                    }
                    result.onFailure { e ->
                        handleFailure(e)
                    }
                }
        }
    }

    fun usernameCheck(username: String) {
        viewModelScope.launch {
            // Loading durumuna çek ve hataları temizle
            updateState {
                it.copy(
                    isChecking = true,
                )
            }

            usernameCheckUseCase(username)
                .catch { e ->
                    handleFailure(e)
                }
                .collect { result ->
                    result.onSuccess {
                        updateState {
                            it.copy(
                                isChecking = false,
                                isUsernameValid = true
                            )
                        }
                    }
                    result.onFailure { _ ->
                        updateState {
                            it.copy(
                                isChecking = false,
                                isUsernameValid = false
                            )
                        }
                    }
                }
        }
    }

    private fun handleSuccess() {
        updateState {
            it.copy(
                isLoading = false,
                isRegisterSuccess = true
            )
        }
    }

    private fun handleFailure(e: Throwable) {
        updateState { state ->
            state.copy(
                isLoading = false,
                isRegisterSuccess = false,
                nameError = if (e is NameException) e.message else null,
                lastnameError = if (e is LastnameException) e.message else null,
                usernameError = if (e is UsernameException) e.message else null,
                emailError = if (e is EmailException) e.message else null,
                passwordError = if (e is PasswordException) e.message else null,
                passwordAgainError = if (e is PasswordAgainException) e.message else null,
                generalError = e.message
            )
        }
    }

    private fun updateState(transform: (RegisterState) -> RegisterState) {
        _uiState.update(transform)
    }
}