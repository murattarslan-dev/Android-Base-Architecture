package com.murattarslan.feature.settings.domain.usecase

import com.murattarslan.feature.settings.domain.repository.SettingsRepository
import javax.inject.Inject

class DarkModeChangeUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {

    suspend operator fun invoke(isDarkMode: Boolean) {
        settingsRepository.setDarkModeStatus(isDarkMode)
    }
}