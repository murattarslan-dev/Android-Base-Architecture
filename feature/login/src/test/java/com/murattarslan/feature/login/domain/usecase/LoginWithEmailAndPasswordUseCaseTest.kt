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
 * 1. Truth: "assertTrue/assertEquals" yerine "assertThat().isEqualTo()" yapısı ile daha akıcı testler.
 * 2. Turbine: Flow akışlarını (özellikle Success/Loading geçişlerini) asenkron olarak yakalamak için en iyi kütüphane.
 */

class LoginWithEmailAndPasswordUseCaseTest {

    private val repository = mockk<LoginRepository>()
    private lateinit var useCase: LoginWithEmailAndPasswordUseCase

    @Before
    fun setup() {
        useCase = LoginWithEmailAndPasswordUseCase(repository)
    }

    @Test
    fun `when email is empty, should return EmailException`() = runTest {
        useCase.invoke("", "password123").test {
            val result = awaitItem()
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()?.message).isEqualTo("Email alanı boş olamaz")
            awaitComplete()
        }
    }

    @Test
    fun `when password is short, should return PasswordException`() = runTest {
        useCase.invoke("test@mail.com", "123").test {
            val result = awaitItem()
            assertThat(result.isFailure).isTrue()
            assertThat(result.exceptionOrNull()?.message).isEqualTo("Şifre en az 8 karakter olmalıdır")
            awaitComplete()
        }
    }

    @Test
    fun `when inputs are valid and repository succeeds, should return Success`() = runTest {
        val entity = LoginEntity("1", "", "Test User", "test@mail.com", "")
        coEvery { repository.loginWithEmailAndPassword(any(), any()) } returns flowOf(Result.success(entity))

        useCase.invoke("test@mail.com", "password123").test {
            val result = awaitItem()
            assertThat(result.isSuccess).isTrue()
            assertThat(result.getOrNull()).isEqualTo(entity)
            awaitComplete()
        }
    }
}