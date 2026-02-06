package com.murattarslan.core.network.di

import com.murattarslan.core.network.local.LocalProvider
import com.murattarslan.core.network.remote.RemoteClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideHttpClient(localProvider: LocalProvider): RemoteClient {
        return RemoteClient(localProvider)
    }
}