package com.murattarslan.feature.home.data.datasource

import com.murattarslan.core.network.remote.RemoteClient
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.home.data.mapper.HealthCheckResponse
import javax.inject.Inject


/**
 * Uzak Veri Kaynağı (API)
 */
class RemoteDataSource @Inject constructor(
    private val clientEngine: RemoteClient
) {
    suspend fun getHealthStatus(): NetworkResult<HealthCheckResponse> {
        return clientEngine.get("health")
    }
}