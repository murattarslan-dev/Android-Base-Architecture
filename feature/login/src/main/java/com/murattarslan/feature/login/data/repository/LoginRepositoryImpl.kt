package com.murattarslan.feature.login.data.repository

import com.murattarslan.core.network.ApiError
import com.murattarslan.core.network.ApiFailure
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.login.data.datasource.LocalDataSource
import com.murattarslan.feature.login.data.datasource.RemoteDataSource
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.murattarslan.feature.login.domain.repository.LoginRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
)
    : LoginRepository {

    override fun loginAsGuest(): Flow<Result<LoginEntity>> {
        return flow {
            emit(Result.success(LoginEntity("Guest", "Guest", "Guest", "Guest", "Guest")))
        }
    }

    override fun loginWithEmailAndPassword(
        email: String,
        password: String
    ): Flow<Result<LoginEntity>> {
        return flow {
            when (val remoteResult = remoteDataSource.loginWithEmailAndPassword(email, password)) {
                is NetworkResult.Success -> {
                    val response = remoteResult.data.data
                    if (response == null) {
                        emit(Result.failure(Exception("Data is null")))
                    } else {
                        localDataSource.setUser(response)
                        emit(Result.success(response.toLoginEntity()))
                    }
                }

                is NetworkResult.Error -> {
                    emit(Result.failure(ApiError(remoteResult.code, remoteResult.message)))
                }

                is NetworkResult.Failure -> {
                    emit(Result.failure(ApiFailure(remoteResult.code, remoteResult.message)))
                }
            }
        }
    }

    override fun loginWithGoogle(googleToken: String): Flow<Result<LoginEntity>> {
        return flow {
            delay(4000)
            emit(Result.failure(Exception("Not implemented")))
        }
    }

}