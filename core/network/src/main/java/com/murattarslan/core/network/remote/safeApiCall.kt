package com.murattarslan.core.network.remote

import com.murattarslan.core.network.NetworkResult
import io.ktor.client.call.body
import io.ktor.client.plugins.ResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.http.HttpStatusCode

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
        } else if (response.status == HttpStatusCode.Unauthorized) {
            redirectLogin()
            NetworkResult.Failure(code = response.status.value, message = response.status.description)
        } else {
            NetworkResult.Failure(code = response.status.value, message = response.status.description)
        }
    } catch (e: ResponseException) {
        NetworkResult.Error(code = e.response.status.value, message = e.message)
    } catch (e: Exception) {
        // Beklenmeyen tüm crash risklerini burada yakalıyoruz
        NetworkResult.Error(message = e.localizedMessage ?: "Unknown Error")
    }
}

fun redirectLogin(){}