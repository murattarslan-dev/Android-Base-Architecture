package com.murattarslan.feature.login

import com.murattarslan.feature.login.data.repository.LoginRepositoryImpl
import com.murattarslan.feature.login.domain.repository.LoginRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object LoginModule {

    @Provides
    fun provideLoginRepository(repositoryImpl: LoginRepositoryImpl): LoginRepository =
        repositoryImpl
}