package com.murattarslan.feature.login.domain.usecase

import com.murattarslan.feature.login.domain.repository.LoginRepository
import javax.inject.Inject

class LoginAsGuestUseCase @Inject constructor(
    private val loginRepository: LoginRepository
) {

    operator fun invoke() = loginRepository.loginAsGuest()
}