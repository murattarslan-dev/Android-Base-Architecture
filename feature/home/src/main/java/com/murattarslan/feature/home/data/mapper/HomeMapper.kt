package com.murattarslan.feature.home.data.mapper

import com.murattarslan.feature.home.domain.entity.HealthCheckEntity

object HomeMapper {

    fun toHomeEntity(response: HealthCheckResponse): HealthCheckEntity {
        return HealthCheckEntity(message = response.status)
    }

    fun fromHomeEntity(entity: HealthCheckEntity): HealthCheckResponse {
        return HealthCheckResponse(status = entity.message)
    }
}
