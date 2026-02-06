package com.murattarslan.feature.settings.domain.usecase

import com.murattarslan.feature.settings.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class NotificationEnabledUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke(): Flow<Result<Boolean>> {
        return settingsRepository.getNotificationEnabled()
    }
}