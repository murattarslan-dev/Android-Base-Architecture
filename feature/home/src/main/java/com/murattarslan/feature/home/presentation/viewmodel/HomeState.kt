package com.murattarslan.feature.home.presentation.viewmodel

import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.home.domain.entity.HealthCheckEntity

/**
 * Ana sayfanın tüm veri alt kümelerini tek bir yapıda toplayan UI State.
 * Her bir parça kendi içinde Loading, Success veya Error olabilir.
 */
data class HomeUiState(
    val healthStatus: UiState<HealthCheckEntity> = UiState.Idle,
    val userGreeting: String = "Merhaba!"
)