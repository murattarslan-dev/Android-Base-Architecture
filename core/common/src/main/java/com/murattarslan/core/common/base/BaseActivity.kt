package com.murattarslan.core.common.base

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


/**
 * Modern Edge-to-Edge desteği sağlayan BaseActivity.
 * Compose veya View tabanlı fark etmeksizin tüm aktiviteler için temel teşkil eder.
 */
abstract class BaseActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Sistem barlarını içeriğin arkasına iter (Edge-to-Edge)
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Root view yüklendikten sonra insets ayarlarını uygula
        applyWindowInsets(window.decorView.rootView)
    }

    /**
     * Alt sınıflar özel bir inset yönetimi istiyorsa bu fonksiyonu override edebilir.
     * Varsayılan olarak sistem barlarının (status/nav) kapladığı alanı dinler.
     */
    protected open fun applyWindowInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}