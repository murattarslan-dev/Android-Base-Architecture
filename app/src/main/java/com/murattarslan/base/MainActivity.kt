package com.murattarslan.base

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.murattarslan.core.common.BaseActivity
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.feature.home.presentation.screen.HomeScreen
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {

    private val homeViewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fragment ve FrameLayout yerine doğrudan Compose setContent kullanıyoruz.
        setContent {
            BaseTheme {
                // Feature modülündeki HomeScreen'i doğrudan çağırıyoruz.
                // İleride burası core:navigation ile kontrol edilen bir NavHost olacak.
                HomeScreen(viewModel = homeViewModel)
            }
        }
    }

    /**
     * Inset yönetimi artık BaseActivity'de enableEdgeToEdge() ile başlıyor.
     * Compose tarafında ise Modifier.systemBarsPadding() veya Scaffold
     * kullanarak daha esnek bir yönetim sağlıyoruz.
     */
}