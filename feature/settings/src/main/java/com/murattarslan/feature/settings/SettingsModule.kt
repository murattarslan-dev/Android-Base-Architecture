package com.murattarslan.feature.settings

import com.murattarslan.feature.settings.data.repository.SettingsRepositoryImpl
import com.murattarslan.feature.settings.domain.repository.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object SettingsModule {

    @Provides
    fun provideSettingsRepository(repositoryImpl: SettingsRepositoryImpl): SettingsRepository =
        repositoryImpl
}