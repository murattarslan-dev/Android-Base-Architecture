package com.murattarslan.feature.login.domain.usecase

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.murattarslan.feature.login.domain.repository.LoginRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * Google ile giriş senaryosunu test eder.
 * Token gönderimini ve sonucun mapping edilmeden iletilmesini doğrular.
 */
class LoginWithGoogleUseCaseTest {

    private lateinit var useCase: LoginWithGoogleUseCase
    private val repository: LoginRepository = mockk()

    @Before
    fun setup() {
        useCase = LoginWithGoogleUseCase(repository)
    }

    @Test
    fun `when valid token provided, should return success from repository`() = runTest {
        // GIVEN
        val token = "valid_google_token"
        val expectedEntity = LoginEntity(token = "", userId = "Guest", username = "Guest", email = "google@mail.com", role = "Guest")
        coEvery { repository.loginWithGoogle(token) } returns flowOf(Result.success(expectedEntity))

        // WHEN & THEN
        useCase(token).test {
            val result = awaitItem()
            assertThat(result.isSuccess).isTrue()
            assertThat(result.getOrNull()?.email).isEqualTo("google@mail.com")
            awaitComplete()
        }
    }

    @Test
    fun `when repository returns failure for google login, usecase should emit same failure`() = runTest {
        // GIVEN
        val token = "invalid_token"
        coEvery { repository.loginWithGoogle(token) } returns flowOf(Result.failure(Exception("Not implemented")))

        // WHEN & THEN
        useCase(token).test {
            val result = awaitItem()
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()?.message).isEqualTo("Not implemented")
            awaitComplete()
        }
    }
}