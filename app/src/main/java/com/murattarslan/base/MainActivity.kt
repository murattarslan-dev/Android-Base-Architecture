package com.murattarslan.base

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.murattarslan.base.nav.AppNavigation
import com.murattarslan.base.splash.SplashViewModel
import com.murattarslan.core.common.base.BaseActivity
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.settings.presentation.viewmodel.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private val splashViewModel: SplashViewModel by viewModels()
    private val settingsViewModel: SettingsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        // Splash ekranının ne kadar süre ekranda kalacağını belirliyoruz
        splashScreen.setKeepOnScreenCondition {
            splashViewModel.isLoading.value
        }

        setContent {
            // Başlangıç rotası splashViewModel içinden gelen duruma göre belirlenir
            val startDestination by splashViewModel.startDestination.collectAsState()

            val darkMode by settingsViewModel.darkMode.collectAsState()
            BaseTheme(darkTheme = darkMode) {

                // NavController örneği oluşturuluyor
                val navController = rememberNavController()

                startDestination?.let {
                    AppNavigation(
                        navController = navController,
                        startDestination = it
                    )
                }
            }
        }
    }

    /**
     * Inset yönetimi artık BaseActivity'de enableEdgeToEdge() ile başlıyor.
     * Compose tarafında ise Modifier.systemBarsPadding() veya Scaffold
     * kullanarak daha esnek bir yönetim sağlıyoruz.
     */
}