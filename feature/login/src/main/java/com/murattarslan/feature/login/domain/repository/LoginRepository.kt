package com.murattarslan.feature.login.domain.repository

import com.murattarslan.feature.login.domain.entity.LoginEntity
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    fun loginWithEmailAndPassword(email: String, password: String): Flow<Result<LoginEntity>>
    fun loginWithGoogle(googleToken: String): Flow<Result<LoginEntity>>
    fun loginAsGuest(): Flow<Result<LoginEntity>>
}