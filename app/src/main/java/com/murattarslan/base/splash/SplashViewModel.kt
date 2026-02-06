package com.murattarslan.base.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.murattarslan.core.network.local.LocalProvider
import com.murattarslan.core.ui.NavigationRoutes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(private val localProvider: LocalProvider) : ViewModel() {

    // Splash ekranının sistem tarafından tutulup tutulmayacağını belirler
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _startDestination = MutableStateFlow<String?>(null)
    val startDestination: StateFlow<String?> = _startDestination.asStateFlow()

    init {
        initApp()
    }

    private fun initApp() {
        viewModelScope.launch {
            // 1. Kritik başlangıç işlemleri (Config çekme, Session kontrolü vb.)
            // Şimdilik 2 saniyelik bir gecikme ile simüle ediyoruz
            delay(2000)

            val isUserLoggedIn = localProvider.token.isNotBlank()

            _startDestination.value =
                if (isUserLoggedIn) NavigationRoutes.HOME_GRAPH else NavigationRoutes.LOGIN_GRAPH

            // 3. Yükleme bitti, Splash ekranı kapanabilir
            _isLoading.value = false
        }
    }
}