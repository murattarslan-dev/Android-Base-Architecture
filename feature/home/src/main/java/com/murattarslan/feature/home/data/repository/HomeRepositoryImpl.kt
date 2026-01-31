package com.murattarslan.feature.home.data.repository

import com.murattarslan.core.network.ApiError
import com.murattarslan.core.network.ApiFailure
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.home.data.datasource.LocalDataSource
import com.murattarslan.feature.home.data.datasource.RemoteDataSource
import com.murattarslan.feature.home.data.mapper.HomeMapper
import com.murattarslan.feature.home.domain.entity.HealthCheckEntity
import com.murattarslan.feature.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) : HomeRepository {

    override suspend fun getHealthStatus(): Flow<Result<HealthCheckEntity>> = flow {
        // 1. Önce yerel cache kontrolü
        localDataSource.getHealthCheckResponse().collect { cachedData ->
            if (cachedData != null)
                emit(Result.success(HomeMapper.toHomeEntity(cachedData)))
        }

        // 2. Uzak sunucudan güncel veriyi çek
        when (val remoteResult = remoteDataSource.getHealthStatus()) {
            is NetworkResult.Success -> {
                // Yeni veriyi yerel kaynağa kaydet (Update cache)
                localDataSource.saveHealthCheckResponse(remoteResult.data)
            }

            is NetworkResult.Error -> {
                // Eğer cache boşsa ve API hata verdiyse hatayı bas
                // Eğer cache doluysa, hata durumunda kullanıcı eski veriyi görmeye devam eder
                emit(Result.failure(ApiFailure(remoteResult.code, remoteResult.message)))
            }

            is NetworkResult.Failure -> {
                // Eğer cache boşsa ve API hata verdiyse hatayı bas
                // Eğer cache doluysa, hata durumunda kullanıcı eski veriyi görmeye devam eder
                emit(Result.failure(ApiError(remoteResult.code, remoteResult.message)))
            }
        }
    }

    override suspend fun refreshHealthStatus() {
        val remoteResult = remoteDataSource.getHealthStatus()
        if (remoteResult is NetworkResult.Success) {
            localDataSource.saveHealthCheckResponse(remoteResult.data)
        }
    }

}