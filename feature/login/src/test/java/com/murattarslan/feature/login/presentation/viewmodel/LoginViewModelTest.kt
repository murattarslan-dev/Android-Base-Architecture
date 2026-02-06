package com.murattarslan.feature.login.presentation.viewmodel

import app.cash.turbine.test
import com.google.common.truth.Truth.assertThat
import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.login.domain.entity.LoginEntity
import com.murattarslan.feature.login.domain.usecase.LoginAsGuestUseCase
import com.murattarslan.feature.login.domain.usecase.LoginWithEmailAndPasswordUseCase
import com.murattarslan.feature.login.domain.usecase.LoginWithGoogleUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val loginUseCase = mockk<LoginWithEmailAndPasswordUseCase>()
    private val googleUseCase = mockk<LoginWithGoogleUseCase>()
    private val guestUseCase = mockk<LoginAsGuestUseCase>()
    private lateinit var viewModel: LoginViewModel

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(loginUseCase, googleUseCase, guestUseCase)
    }

    @Test
    fun `login process should update state to Success`() = runTest {
        val entity = LoginEntity("1", "", "Test User", "test@mail.com", "")
        coEvery { loginUseCase.invoke(any(), any()) } returns flowOf(Result.success(entity))

        // Turbine ile StateFlow'u test ediyoruz
        viewModel.uiState.test {
            // İlk state (Idle/Initial)
            assertThat(awaitItem().loginStatus).isInstanceOf(UiState.Idle::class.java)

            viewModel.login("test@mail.com", "password123")

            // Güncellenmiş state (Success)
            val updatedState = awaitItem()
            assertThat(updatedState.loginStatus).isInstanceOf(UiState.Success::class.java)
            assertThat((updatedState.loginStatus as UiState.Success).data).isEqualTo(entity)
            assertThat(updatedState.isButtonEnabled).isTrue()

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `google login failure should update error states correctly`() = runTest {
        val errorMessage = "Google authentication failed"
        coEvery { googleUseCase.invoke(any()) } returns flowOf(Result.failure(Exception(errorMessage)))

        viewModel.uiState.test {
            skipItems(1) // İlk state'i atla

            viewModel.googleLogin()

            val errorState = awaitItem()
            assertThat(errorState.googleLoginStatus).isInstanceOf(UiState.Error::class.java)
            assertThat((errorState.googleLoginStatus as UiState.Error).message).isEqualTo(errorMessage)

            cancelAndIgnoreRemainingEvents()
        }
    }
}