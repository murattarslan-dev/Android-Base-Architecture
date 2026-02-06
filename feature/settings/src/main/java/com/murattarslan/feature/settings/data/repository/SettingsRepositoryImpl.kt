package com.murattarslan.feature.settings.data.repository

import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.settings.data.datasource.LocalDataSource
import com.murattarslan.feature.settings.data.datasource.RemoteDataSource
import com.murattarslan.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) : SettingsRepository {

    override suspend fun getDarkModeStatus(): Flow<Result<Boolean>> {
        return localDataSource.getDarkMode().map {
            Result.success(it ?: false)
        }
    }

    override suspend fun setDarkModeStatus(value: Boolean) {
        localDataSource.setDarkMode(value)
    }

    override suspend fun getNotificationEnabled(): Flow<Result<Boolean>> {
        return localDataSource.getNotificationEnabled().map {
            Result.success(it ?: false)
        }
    }

    override suspend fun setNotificationEnabled(value: Boolean) {
        localDataSource.setNotificationEnabled(value)
    }

    override suspend fun logout(): Flow<Result<Boolean>> {
        val remoteResult = remoteDataSource.logout()
        if (remoteResult is NetworkResult.Success) {
            localDataSource.logout()
            return flowOf(Result.success(true))
        }
        return flowOf(Result.failure(Exception("Logout failed")))
    }
}