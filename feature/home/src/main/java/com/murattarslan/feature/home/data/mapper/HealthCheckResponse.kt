package com.murattarslan.feature.home.data.mapper

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HealthCheckResponse(
    @SerialName("status")
    val status: String
)
