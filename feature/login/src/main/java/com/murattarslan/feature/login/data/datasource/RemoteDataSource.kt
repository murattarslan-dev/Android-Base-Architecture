package com.murattarslan.feature.login.data.datasource

import com.murattarslan.core.network.BaseResponse
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.core.network.remote.RemoteClient
import com.murattarslan.feature.login.data.mapper.LoginResponse
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val clientEngine: RemoteClient
) {
    suspend fun loginWithEmailAndPassword(
        email: String,
        password: String
    ): NetworkResult<BaseResponse<LoginResponse>> {
        return clientEngine.post("login", mapOf("email" to email, "password" to password))
    }

}