package com.murattarslan.feature.home.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class HealthCheckEntity(
    val message: String
)
