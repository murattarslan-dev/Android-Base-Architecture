package com.murattarslan.feature.home

import com.murattarslan.feature.home.data.repository.HomeRepositoryImpl
import com.murattarslan.feature.home.domain.repository.HomeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HomeModule {

    @Provides
    fun provideHomeRepository(repositoryImpl: HomeRepositoryImpl): HomeRepository = repositoryImpl
}