package com.murattarslan.feature.login.domain.usecase

import com.murattarslan.core.network.ApiError
import com.murattarslan.core.network.ApiFailure
import com.murattarslan.feature.login.domain.entity.EmailException
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.murattarslan.feature.login.domain.entity.PasswordException
import com.murattarslan.feature.login.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LoginWithEmailAndPasswordUseCase @Inject constructor(
    private val loginRepository: LoginRepository
) {
    operator fun invoke(email: String, password: String): Flow<Result<LoginEntity>> {
        // 1. Önce validasyon kontrolü yap (Seçilen mantık modernize edildi)
        validateInputs(email, password)?.let { error ->
            return flowOf(Result.failure(error))
        }

        // 2. Repository akışını dönüştürerek ilet
        return loginRepository.loginWithEmailAndPassword(email, password)
            .map { result ->
                result.fold(
                    onSuccess = { Result.success(it) },
                    onFailure = { e -> Result.failure(mapToDomainException(e)) }
                )
            }
    }

    private fun validateInputs(email: String, password: String): Exception? {
        return when {
            email.isEmpty() -> EmailException("Email alanı boş olamaz")
            !email.contains("@") -> EmailException("Geçersiz email adresi")
            password.isEmpty() -> PasswordException("Şifre alanı boş olamaz")
            password.length < 8 -> PasswordException("Şifre en az 8 karakter olmalıdır")
            else -> null
        }
    }

    private fun mapToDomainException(e: Throwable): Throwable {
        return when (e) {
            is ApiError -> {
                if (e.code == 401) PasswordException("Hatalı şifre veya e-posta")
                else e
            }
            is ApiFailure -> {
                if (e.code == 401) PasswordException("Hatalı şifre veya e-posta")
                else e
            }
            else -> e
        }
    }
}