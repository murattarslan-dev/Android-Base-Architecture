package com.murattarslan.base.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() : ViewModel() {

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

            // 2. Yönlendirme kararını ver
            // Örnek Senaryo: Kullanıcı login değilse "auth", login ise "home"
            val isUserLoggedIn = false // Bu bilgi Repository'den gelecek

            _startDestination.value = "home"

            // 3. Yükleme bitti, Splash ekranı kapanabilir
            _isLoading.value = false
        }
    }
}