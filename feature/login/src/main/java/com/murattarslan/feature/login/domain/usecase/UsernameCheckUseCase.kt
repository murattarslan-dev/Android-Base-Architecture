package com.murattarslan.feature.login.domain.usecase

import com.murattarslan.feature.login.domain.entity.EmailException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class UsernameCheckUseCase @Inject constructor()  {

    operator fun invoke(username: String): Flow<Result<Boolean>> {
        if (username.trim().isEmpty()) {
            return flowOf(Result.failure(Exception("Boş alanları doldurun")))
        }
        return flow {
            delay(100)
            if (username != "marslan")
                emit(Result.failure(EmailException("Herşey doğru ama api yok")))
            else
                emit(Result.success(true))
        }
    }

}