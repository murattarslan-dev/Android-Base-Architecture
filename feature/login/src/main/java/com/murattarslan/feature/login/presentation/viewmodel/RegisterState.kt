package com.murattarslan.feature.login.presentation.viewmodel

data class RegisterState(
    val isLoading: Boolean = false,
    val isChecking: Boolean = false,
    val isUsernameValid: Boolean = false,
    val isRegisterSuccess: Boolean = false,
    val emailError: String? = null,
    val nameError: String? = null,
    val lastnameError: String? = null,
    val usernameError: String? = null,
    val passwordError: String? = null,
    val passwordAgainError: String? = null,
    val generalError: String? = null
)
