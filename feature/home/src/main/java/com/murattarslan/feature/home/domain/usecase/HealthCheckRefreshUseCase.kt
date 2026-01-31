package com.murattarslan.feature.home.domain.usecase

import com.murattarslan.feature.home.domain.entity.HealthCheckEntity
import com.murattarslan.feature.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HealthCheckRefreshUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {

    suspend operator fun invoke() {
        return homeRepository.refreshHealthStatus()
    }
}