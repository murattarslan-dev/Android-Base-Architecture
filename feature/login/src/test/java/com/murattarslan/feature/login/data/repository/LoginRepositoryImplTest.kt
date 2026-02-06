package com.murattarslan.feature.login.data.repository

import com.murattarslan.core.network.ApiError
import com.murattarslan.core.network.ApiFailure
import com.murattarslan.core.network.NetworkResult
import com.murattarslan.feature.login.data.datasource.LocalDataSource
import com.murattarslan.feature.login.data.datasource.RemoteDataSource
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.google.common.truth.Truth.assertThat
import com.murattarslan.core.network.BaseResponse
import com.murattarslan.feature.login.data.mapper.LoginResponse
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * Repository testleri, Data ve Domain katmanları arasındaki köprüyü doğrular.
 * Burada RemoteDataSource'dan gelen farklı NetworkResult senaryolarının
 * Domain modeline (LoginEntity) ve Result tipine doğru maplendiğinden emin oluruz.
 */
class LoginRepositoryImplTest {

    private lateinit var repository: LoginRepositoryImpl
    private val remoteDataSource = mockk<RemoteDataSource>()
    private val localDataSource = mockk<LocalDataSource>(relaxed = true)

    @Before
    fun setup() {
        repository = LoginRepositoryImpl(remoteDataSource, localDataSource)
    }

    @Test
    fun `loginAsGuest should return success with guest entity`() = runTest {
        // WHEN: Misafir girişi yapıldığında
        val result = repository.loginAsGuest().first()

        // THEN: Beklenen misafir bilgilerinin döndüğü doğrulanır
        assertThat(result.isSuccess).isTrue()
        assertThat(result.getOrNull()?.username).isEqualTo("Guest")
    }

    @Test
    fun `loginWithEmailAndPassword should save user to local and return success when remote is successful`() = runTest {
        // GIVEN: Remote'dan gelen başarılı yanıt modeli
        val mockUserResponse = LoginResponse.User(id = "1", username = "Murat", email = "test@mail.com", role = "user")
        val mockResponse = BaseResponse(data = LoginResponse(token = "token123", user = mockUserResponse), success = true, message = "Success")

        coEvery {
            remoteDataSource.loginWithEmailAndPassword("test@mail.com", "123456")
        } returns NetworkResult.Success(mockResponse)

        // WHEN: Giriş metodu çağrıldığında
        val result = repository.loginWithEmailAndPassword("test@mail.com", "123456").first()

        // THEN: 1. Verinin localDataSource'a kaydedildiği doğrulanır
        coVerify { localDataSource.setUser(mockResponse.data!!) }

        // THEN: 2. Dönen sonucun LoginEntity'ye başarıyla dönüştüğü doğrulanır
        assertThat(result.isSuccess).isTrue()
        assertThat(result.getOrNull()?.email).isEqualTo("test@mail.com")
    }

    @Test
    fun `loginWithEmailAndPassword should return failure when remote data is null`() = runTest {
        // GIVEN: API başarılı döndü ama data gövdesi boş
        coEvery {
            remoteDataSource.loginWithEmailAndPassword(any(), any())
        } returns NetworkResult.Success(BaseResponse(data = null, success = false))

        // WHEN: Giriş yapıldığında
        val result = repository.loginWithEmailAndPassword("test@mail.com", "123").first()

        // THEN: Result.failure dönmeli
        assertThat(result.isFailure).isTrue()
        assertThat(result.exceptionOrNull()?.message).isEqualTo("Data is null")
    }

    @Test
    fun `loginWithEmailAndPassword should return ApiError when remote returns error`() = runTest {
        // GIVEN: 401 Unauthorized hatası
        val errorCode = 401
        val errorMessage = "Yetkisiz"
        coEvery {
            remoteDataSource.loginWithEmailAndPassword(any(), any())
        } returns NetworkResult.Error(errorCode, errorMessage)

        // WHEN: Giriş yapıldığında
        val result = repository.loginWithEmailAndPassword("test@mail.com", "123").first()

        // THEN: Sonucun ApiError tipinde olduğu doğrulanır
        assertThat(result.isFailure).isTrue()
        val exception = result.exceptionOrNull()
        assertThat(exception).isInstanceOf(ApiError::class.java)
        assertThat((exception as ApiError).code).isEqualTo(errorCode)
    }

    @Test
    fun `loginWithEmailAndPassword should return ApiFailure when network fails`() = runTest {
        // GIVEN: Bağlantı hatası (Timeout vb)
        coEvery {
            remoteDataSource.loginWithEmailAndPassword(any(), any())
        } returns NetworkResult.Failure(0, "Bağlantı koptu")

        // WHEN: Giriş yapıldığında
        val result = repository.loginWithEmailAndPassword("test@mail.com", "123").first()

        // THEN: Sonucun ApiFailure olduğu doğrulanır
        assertThat(result.isFailure).isTrue()
        assertThat(result.exceptionOrNull()).isInstanceOf(ApiFailure::class.java)
    }
}