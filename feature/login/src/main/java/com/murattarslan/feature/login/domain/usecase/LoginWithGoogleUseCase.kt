package com.murattarslan.feature.login.domain.usecase

import com.murattarslan.feature.login.domain.repository.LoginRepository
import javax.inject.Inject

class LoginWithGoogleUseCase @Inject constructor(
    private val loginRepository: LoginRepository
) {

    operator fun invoke(googleToken: String) = loginRepository.loginWithGoogle(googleToken)
}