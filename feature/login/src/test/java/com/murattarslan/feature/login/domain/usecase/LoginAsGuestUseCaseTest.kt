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
 * Misafir girişi iş mantığını test eder.
 * Repository'den gelen başarılı/başarısız sonuçların doğru iletildiğini doğrular.
 */
class LoginAsGuestUseCaseTest {

    private lateinit var useCase: LoginAsGuestUseCase
    private val repository: LoginRepository = mockk()

    @Before
    fun setup() {
        useCase = LoginAsGuestUseCase(repository)
    }

    @Test
    fun `when invoke called, should return success result from repository`() = runTest {
        // GIVEN
        val expectedEntity = LoginEntity(token = "", userId = "Guest", username = "Guest", email = "Guest", role = "Guest")
        coEvery { repository.loginAsGuest() } returns flowOf(Result.success(expectedEntity))

        // WHEN & THEN
        useCase().test {
            val result = awaitItem()
            assertThat(result.isSuccess).isTrue()
            assertThat(result.getOrNull()?.username).isEqualTo("Guest")
            awaitComplete()
        }
    }

    @Test
    fun `when repository returns failure, usecase should emit failure`() = runTest {
        // GIVEN
        val exception = Exception("Guest login failed")
        coEvery { repository.loginAsGuest() } returns flowOf(Result.failure(exception))

        // WHEN & THEN
        useCase().test {
            val result = awaitItem()
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()?.message).isEqualTo("Guest login failed")
            awaitComplete()
        }
    }
}