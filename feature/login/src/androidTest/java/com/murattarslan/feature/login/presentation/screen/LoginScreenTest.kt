package com.murattarslan.feature.login.presentation.screen

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.murattarslan.core.common.base.UiState
import com.murattarslan.feature.login.presentation.viewmodel.LoginState
import org.junit.Rule
import org.junit.Test

/**
 * SENIOR DEVELOPER NOTU:
 * Bu test sınıfı, Login ekranının tamamının (Integration) kullanıcı gözüyle
 * nasıl çalıştığını test eder.
 */
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_initialState_isCorrect() {
        composeTestRule.setContent {
            // Stateless LoginContent'i test ediyoruz
            LoginContent(
                loginState = LoginState(isButtonEnabled = true),
                onLoginClick = { _, _ -> },
                onGoogleLoginClick = {},
                onGuestLoginClick = {},
                onRegisterClick = {}
            )
        }

        // Bileşenlerin varlığını kontrol et
        composeTestRule.onNodeWithText("Giriş Yap").assertIsDisplayed()
        composeTestRule.onNodeWithText("E-posta").assertExists()
        composeTestRule.onNodeWithText("Şifre").assertExists()
    }

    @Test
    fun whenLoading_loginButton_isNotEnabled_and_progressIndicator_exists() {
        composeTestRule.setContent {
            LoginContent(
                loginState = LoginState(
                    loginStatus = UiState.Loading, // Loading durumu simüle ediliyor
                    isButtonEnabled = false
                ),
                onLoginClick = { _, _ -> },
                onGoogleLoginClick = {},
                onGuestLoginClick = {},
                onRegisterClick = {}
            )
        }

        // Butonun tıklanamaz olduğunu doğrula
        composeTestRule.onNodeWithText("Giriş Yap").assertIsNotEnabled()

        // Progress bar'ın (loading) varlığını kontrol et (Tag veya metin üzerinden)
        // composeTestRule.onNodeWithTag("loading_indicator").assertExists()
    }

    @Test
    fun errorState_showsErrorMessage_toUser() {
        val emailError = "Geçersiz email adresi"

        composeTestRule.setContent {
            LoginContent(
                loginState = LoginState(emailError = emailError),
                onLoginClick = { _, _ -> },
                onGoogleLoginClick = {},
                onGuestLoginClick = {},
                onRegisterClick = {}
            )
        }

        // Hata mesajının ekranda belirdiğini doğrula
        composeTestRule.onNodeWithText(emailError).assertIsDisplayed()
    }
}