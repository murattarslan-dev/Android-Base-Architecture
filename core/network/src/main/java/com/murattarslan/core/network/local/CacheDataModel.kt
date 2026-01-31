package com.murattarslan.core.network.local

import kotlinx.serialization.Serializable

@Serializable
class CacheDataModel<T>(
    val data: T? = null,
    val message: String? = null,
    val createdAt: String? = null,
)
