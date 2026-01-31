package com.murattarslan.feature.home.domain.repository

import com.murattarslan.feature.home.domain.entity.HealthCheckEntity
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    suspend fun getHealthStatus(): Flow<Result<HealthCheckEntity>>
    suspend fun refreshHealthStatus()
}