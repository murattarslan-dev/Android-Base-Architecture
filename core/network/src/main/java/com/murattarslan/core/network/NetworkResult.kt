package com.murattarslan.core.network

/**
 * Network sonuçlarını sarmalayan Sealed Class.
 * Crash-free hedefi için tüm istisnaları yakalar.
 */
sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int? = null, val message: String? = null) : NetworkResult<Nothing>()
    data class Failure(val code: Int? = null, val message: String? = null) : NetworkResult<Nothing>()
}