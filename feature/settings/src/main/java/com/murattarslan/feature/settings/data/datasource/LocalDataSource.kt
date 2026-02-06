package com.murattarslan.feature.settings.data.datasource

import com.murattarslan.core.network.local.LocalClient
import com.murattarslan.core.network.local.LocalProvider
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDataSource @Inject constructor(
    private val clientEngine: LocalClient,
    private val localProvider: LocalProvider
) {

    suspend fun getDarkMode(): Flow<Boolean?> = clientEngine.get("DarkMode")

    suspend fun setDarkMode(data: Boolean) {
        clientEngine.put("DarkMode", data)
    }

    suspend fun getNotificationEnabled(): Flow<Boolean?> = clientEngine.get("NotificationEnabled")

    suspend fun setNotificationEnabled(data: Boolean) {
        clientEngine.put("NotificationEnabled", data)
    }

    suspend fun getLanguage(): Flow<String?> = clientEngine.get("Language")

    suspend fun setLanguage(data: String) {
        clientEngine.put("Language", data)
    }

    suspend fun logout(){
        localProvider.token = ""
        localProvider.id = ""
        localProvider.name = ""
        localProvider.email = ""
        localProvider.role = ""
    }
}