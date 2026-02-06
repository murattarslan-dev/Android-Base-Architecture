package com.murattarslan.feature.settings.data.datasource

import com.murattarslan.core.network.NetworkResult
import com.murattarslan.core.network.remote.RemoteClient
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val clientEngine: RemoteClient
) {
    suspend fun getDarkMode(): NetworkResult<Boolean> {
        return clientEngine.get("settings")
    }

    suspend fun setDarkMode(): NetworkResult<Boolean> {
        return clientEngine.post("settings", mapOf("DarkMode" to true))
    }

    suspend fun getNotificationEnabled(): NetworkResult<Boolean> {
        return clientEngine.get("settings")
    }

    suspend fun setNotificationEnabled(): NetworkResult<Boolean> {
        return clientEngine.post("settings", mapOf("notificationEnabled" to true))
    }

    suspend fun logout(): NetworkResult<String> {
        return clientEngine.post("logout", mapOf<String, Any>())
    }
}