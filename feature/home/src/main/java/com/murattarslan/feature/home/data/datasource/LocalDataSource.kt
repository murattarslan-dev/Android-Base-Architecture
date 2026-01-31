package com.murattarslan.feature.home.data.datasource

import com.murattarslan.core.network.local.LocalClient
import com.murattarslan.feature.home.data.mapper.HealthCheckResponse
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalDataSource @Inject constructor(
    private val clientEngine: LocalClient
) {

    suspend fun getHealthCheckResponse(): Flow<HealthCheckResponse?> = clientEngine.get("HealthCheckResponse")

    suspend fun saveHealthCheckResponse(data: HealthCheckResponse) {
        clientEngine.put("HealthCheckResponse", data)
    }
}