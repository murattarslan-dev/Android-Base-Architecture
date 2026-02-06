package com.murattarslan.feature.settings.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    suspend fun getDarkModeStatus(): Flow<Result<Boolean>>
    suspend fun setDarkModeStatus(value: Boolean)
    suspend fun getNotificationEnabled(): Flow<Result<Boolean>>
    suspend fun setNotificationEnabled(value: Boolean)
    suspend fun logout(): Flow<Result<Boolean>>
}