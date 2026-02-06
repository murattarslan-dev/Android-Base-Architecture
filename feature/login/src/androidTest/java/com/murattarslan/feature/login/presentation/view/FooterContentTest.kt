package com.murattarslan.feature.login.presentation.view

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import io.mockk.confirmVerified
import org.junit.Rule
import org.junit.Test
import io.mockk.mockk
import io.mockk.verify

/**
 * SENIOR DEVELOPER NOTU:
 * UI testlerinde 'createComposeRule' kullanarak bir test ortamı oluştururuz.
 * Bu testler 'androidTest' dizini altında çalıştırılmalıdır çünkü gerçek bir cihaz/emülatör ortamı gerektirir.
 */
class FooterContentTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // Context'e erişerek string kaynaklarını (R.string) dinamik olarak alabiliriz
    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun footerContent_displaysCorrectText() {
        // GIVEN: FooterContent ekrana çiziliyor
        composeTestRule.setContent {
            FooterContent(onNavigate = {})
        }

        // THEN: Beklenen metnin ekranda olduğu doğrulanır (Hardcoded String yerine R.string kullanımı daha profesyoneldir)
        // val expectedText = context.getString(R.string.no_account_yet)
        // composeTestRule.onNodeWithText(expectedText).assertIsDisplayed()

        composeTestRule.onNodeWithText("Henüz bir hesabınız yok mu?").assertIsDisplayed()
    }

    @Test
    fun footerContent_clickNavigatesToCorrectRoute() {
        // GIVEN: Navigasyon callback'i mock'lanıyor
        val onNavigateMock = mockk<(String) -> Unit>(relaxed = true)

        composeTestRule.setContent {
            FooterContent(onNavigate = onNavigateMock)
        }

        // WHEN: Kayıt Ol butonuna tıklandığında (Semantic tree üzerinden bulma)
        composeTestRule.onNodeWithText("Kayıt Ol").performClick()

        // THEN: Callback'in doğru route ile tetiklendiği doğrulanır
        // Senior Tip: "register" gibi sabitleri bir 'NavigationRoutes' objesinden çekmek daha iyidir.
        verify { onNavigateMock("register") }
        confirmVerified(onNavigateMock)
    }
}