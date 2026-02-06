package com.murattarslan.feature.login.presentation.viewmodel

import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.login.domain.entity.LoginEntity

/**
 * Ana sayfanın tüm veri alt kümelerini tek bir yapıda toplayan UI State.
 * Her bir parça kendi içinde Loading, Success veya Error olabilir.
 */
data class LoginState(
    val loginStatus: UiState<LoginEntity> = UiState.Idle,
    val googleLoginStatus: UiState<LoginEntity> = UiState.Idle,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isButtonEnabled: Boolean = true
)