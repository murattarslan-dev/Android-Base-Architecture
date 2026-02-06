package com.murattarslan.core.network.remote

import android.util.Log
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.core.network.local.LocalProvider
import com.murattarslan.core.network.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.accept
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.headers
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Ktor Client merkezi konfigürasyonu.
 * CIO motorunu kullanır ve JSON serileştirme ayarlarını yapar.
 */
@Singleton
class RemoteClient @Inject constructor(
    val localProvider: LocalProvider
) {

    /**
     * HttpClient ilklendirmesi ağır bir işlem olduğu ve disk erişimi tetiklediği için
     * bu bloğu runBlocking(Dispatchers.IO) ile sarmalıyoruz.
     * Hilt bu sınıfı ana thread'de inject etse bile başlatma güvenli thread'de yapılır.
     */
    val client: HttpClient by lazy {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }

            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        Log.d("KTOR_LOG", message)
                    }
                }
                level = LogLevel.ALL
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
                socketTimeoutMillis = 15000
            }

            defaultRequest {
                url(BuildConfig.BASE_URL)
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
                if (localProvider.token.isNotEmpty())
                    bearerAuth(localProvider.token)
                header("X-Platform", "Android")
                header("X-App-Version", BuildConfig.VERSION_NAME)
                header("X-App-Build", BuildConfig.VERSION_CODE)
                header("X-Device-Model", android.os.Build.MODEL)
                header("X-Device-Manufacturer", android.os.Build.MANUFACTURER)
                header("X-Device-Brand", android.os.Build.BRAND)
                header("X-Device-Hardware", android.os.Build.HARDWARE)
                header("X-Device-SDK", android.os.Build.VERSION.SDK_INT.toString())
                header("X-Device-Release", android.os.Build.VERSION.RELEASE)
                header("X-Device-Incremental", android.os.Build.VERSION.INCREMENTAL)
                header("X-Device-Board", android.os.Build.BOARD)
            }
        }
    }

    /**
     * Core modülünde tanımlanan bu metod, Feature modüllerinin
     * Ktor detaylarını bilmeden GET isteği atmasını sağlar.
     */
    suspend inline fun <reified T> get(url: String, parameters: Map<String, Any>? = null): NetworkResult<T> {
        return safeApiCall {
            client.get(url) {
                parameters?.keys?.forEach {
                    parameter(it, parameters[it])
                }
            }
        }
    }

    suspend inline fun <reified T> post(url: String, body: Any, parameters: Map<String, Any>? = null): NetworkResult<T> {
        return safeApiCall {
            client.post(url) {
                setBody(body)
                parameters?.keys?.forEach {
                    parameter(it, parameters[it])
                }
            }
        }
    }
}