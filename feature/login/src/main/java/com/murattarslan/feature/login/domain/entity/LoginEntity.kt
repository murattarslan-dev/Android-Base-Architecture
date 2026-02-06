package com.murattarslan.feature.login.domain.entity

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

@Keep
@Serializable
data class LoginEntity(
    val token: String?,
    val userId: String?,
    val username: String?,
    val email: String?,
    val role: String?
)
