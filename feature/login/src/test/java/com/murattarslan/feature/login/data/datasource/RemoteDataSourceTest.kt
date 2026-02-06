package com.murattarslan.feature.login.data.datasource

import com.murattarslan.core.network.NetworkResult
import com.murattarslan.core.network.remote.RemoteClient
import com.google.common.truth.Truth.assertThat
import com.murattarslan.core.network.BaseResponse
import com.murattarslan.feature.login.data.mapper.LoginResponse
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * API'den bozuk veri gelmesi (Parsing Error) veya tip uyuşmazlığı durumları
 * 'NetworkResult.Failure' olarak ele alınmalıdır.
 */
class RemoteDataSourceTest {

    private lateinit var remoteDataSource: RemoteDataSource
    private lateinit var remoteClient: RemoteClient

    @Before
    fun setup() {
        remoteClient = mockk<RemoteClient>()
        remoteDataSource = RemoteDataSource(remoteClient)
    }

    @Test
    fun `login request returns success when remote client returns success`() = runTest {
        val mockUser = LoginResponse(token = null, user = LoginResponse.User(id = "1", username = "Murat Arslan", email = "test@mail.com", role = "user"))
        val expectedResponse = NetworkResult.Success(
            BaseResponse(data = mockUser, success = true, message = "Success")
        )

        coEvery {
            remoteClient.post<BaseResponse<LoginResponse>>(any(), any(), any())
        } returns expectedResponse

        val result = remoteDataSource.loginWithEmailAndPassword("test@mail.com", "123456")

        assertThat(result).isInstanceOf(NetworkResult.Success::class.java)
    }

    @Test
    fun `login request returns failure when API returns malformed json or type mismatch`() = runTest {
        // GIVEN: API'den beklenen obje yerine bambaşka bir şey (örn: Array) geldiğinde
        // Ktor veya senin 'safeApiCall' yapın bir Failure dönecektir.
        val parsingErrorMessage = "Serializer has failed to parse the response: Expected object but found array"
        val failureResponse = NetworkResult.Failure(0, parsingErrorMessage)

        coEvery {
            remoteClient.post<BaseResponse<LoginResponse>>(any(), any(), any())
        } returns failureResponse

        // WHEN: Bozuk veri dönecek olan çağrı yapıldığında
        val result = remoteDataSource.loginWithEmailAndPassword("test@mail.com", "123")

        // THEN: Sonucun Failure olduğu ve mesajın parse hatasını içerdiği doğrulanır
        assertThat(result).isInstanceOf(NetworkResult.Failure::class.java)
        assertThat((result as NetworkResult.Failure).message).contains("Expected object")
    }

    @Test
    fun `login request returns error when remote client returns 401`() = runTest {
        val errorResponse = NetworkResult.Error(401, "Hatalı giriş bilgileri")

        coEvery {
            remoteClient.post<BaseResponse<LoginResponse>>(any(), any(), any())
        } returns errorResponse

        val result = remoteDataSource.loginWithEmailAndPassword("wrong@mail.com", "wrong")

        assertThat(result).isInstanceOf(NetworkResult.Error::class.java)
        assertThat((result as NetworkResult.Error).code).isEqualTo(401)
    }
}