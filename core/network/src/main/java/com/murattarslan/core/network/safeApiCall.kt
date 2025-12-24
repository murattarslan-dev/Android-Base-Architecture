package com.murattarslan.core.network

import io.ktor.client.call.body
import io.ktor.client.plugins.ResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.utils.io.errors.IOException

/**
 * Ktor için güvenli istek fonksiyonu.
 * Zero-crash politikası gereği catch bloğu içinde tüm Exception'lar yönetilir.
 */
suspend inline fun <reified T> safeApiCall(
    call: () -> HttpResponse
): NetworkResult<T> {
    return try {
        val response = call()
        if (response.status.value in 200..299) {
            NetworkResult.Success(response.body<T>())
        } else {
            NetworkResult.Error(code = response.status.value, message = response.status.description)
        }
    } catch (e: ResponseException) {
        NetworkResult.Error(code = e.response.status.value, message = e.message)
    } catch (e: IOException) {
        NetworkResult.NetworkError
    } catch (e: Exception) {
        // Beklenmeyen tüm crash risklerini burada yakalıyoruz
        NetworkResult.Error(message = e.localizedMessage ?: "Unknown Error")
    }
}