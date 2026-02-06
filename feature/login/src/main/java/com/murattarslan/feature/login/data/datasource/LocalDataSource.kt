package com.murattarslan.feature.login.data.datasource

import com.murattarslan.core.common.extension.orEmpty
import com.murattarslan.core.network.local.LocalClient
import com.murattarslan.core.network.local.LocalProvider
import com.murattarslan.feature.login.data.mapper.LoginResponse
import javax.inject.Inject

class LocalDataSource @Inject constructor(
    private val clientEngine: LocalClient,
    private val localProvider: LocalProvider
) {

    suspend fun getUser(): LoginResponse {
        return LoginResponse(
            token = localProvider.token,
            user = LoginResponse.User(
                id = localProvider.id,
                username = localProvider.name,
                email = localProvider.email,
                role = localProvider.role
            )
        )
    }

    suspend fun setUser(loginResponse: LoginResponse) {
        localProvider.token = loginResponse.token.orEmpty()
        localProvider.id = loginResponse.user?.id.orEmpty()
        localProvider.name = loginResponse.user?.username.orEmpty()
        localProvider.email = loginResponse.user?.email.orEmpty()
        localProvider.role = loginResponse.user?.role.orEmpty()
    }

}