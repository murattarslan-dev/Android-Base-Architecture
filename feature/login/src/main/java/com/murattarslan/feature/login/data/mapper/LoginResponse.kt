package com.murattarslan.feature.login.data.mapper

import com.murattarslan.core.common.extension.orEmpty
import com.murattarslan.feature.login.domain.entity.LoginEntity
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String?,
    val user: User?
){
    @Serializable
    data class User(
        val id: String?,
        val username: String?,
        val email: String?,
        val role: String?
    )

    fun toLoginEntity(): LoginEntity {
        return LoginEntity(
            token = token.orEmpty(),
            userId = user?.id.orEmpty(),
            username = user?.username.orEmpty(),
            email = user?.email.orEmpty(),
            role = user?.role.orEmpty()
        )
    }
}