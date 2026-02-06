package com.murattarslan.feature.login.domain.usecase

import com.murattarslan.core.network.ApiError
import com.murattarslan.core.network.ApiFailure
import com.murattarslan.feature.login.domain.entity.EmailException
import com.murattarslan.feature.login.domain.entity.LastnameException
import com.murattarslan.feature.login.domain.entity.NameException
import com.murattarslan.feature.login.domain.entity.PasswordAgainException
import com.murattarslan.feature.login.domain.entity.PasswordException
import com.murattarslan.feature.login.domain.entity.UsernameException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class RegisterUseCase @Inject constructor() {

    operator fun invoke(
        email: String,
        name: String,
        lastname: String,
        username: String,
        password: String,
        passwordAgain: String,
        inviteCode: String?
    ): Flow<Result<Boolean>> {
        validateInputs(email, name, lastname, username, password, passwordAgain)?.let { error ->
            return flowOf(Result.failure(error))
        }
        return flow {
            delay(4000)
            emit(Result.failure(Exception("Herşey doğru ama api yok")))
        }
    }


    private fun validateInputs(
        email: String,
        name: String,
        lastname: String,
        username: String,
        password: String,
        passwordAgain: String,
    ): Exception? {
        return when {
            name.isEmpty() -> NameException("İsim alanı boş olamaz")
            lastname.isEmpty() -> LastnameException("Soyisim alanı boş olamaz")
            email.isEmpty() -> EmailException("Email alanı boş olamaz")
            username.isEmpty() -> UsernameException("Kullanıcı adı alanı boş olamaz")
            password.isEmpty() -> PasswordException("Şifre alanı boş olamaz")
            passwordAgain.isEmpty() -> PasswordAgainException("Şifre tekrarı alanı boş olamaz")
            !email.contains("@") -> EmailException("Geçersiz email adresi")
            password.length < 8 -> PasswordException("Şifre en az 8 karakter olmalıdır")
            password != passwordAgain -> PasswordAgainException("Şifreler uyuşmuyor")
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