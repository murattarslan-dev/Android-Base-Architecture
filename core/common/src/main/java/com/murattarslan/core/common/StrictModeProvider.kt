package com.murattarslan.core.common

import android.os.Build
import android.os.StrictMode

/**
 * Uygulama başlatılırken çağrılmalıdır.
 * Sadece DEBUG modunda çalışarak performans darboğazlarını geliştirme anında gösterir.
 */
object StrictModeProvider {
    fun enable() {
        // Thread Politikası: Network veya Disk işlemlerini main thread'de yakalar
        StrictMode.setThreadPolicy(
            StrictMode.ThreadPolicy.Builder()
                .detectDiskReads()
                .detectDiskWrites()
                .detectNetwork()
                .detectCustomSlowCalls()
                .penaltyLog()
                .penaltyDeath() // Zero-Crash politikası için debug'da direkt durdurur
                .build()
        )

        // VM Politikası: Bellek sızıntılarını ve kapatılmayan kaynakları yakalar
        val vmPolicyBuilder = StrictMode.VmPolicy.Builder()
            .detectLeakedSqlLiteObjects()
            .detectLeakedClosableObjects()
            .detectActivityLeaks()
            .detectFileUriExposure()
            .detectLeakedRegistrationObjects()
            .penaltyLog()

        // Android Nougat ve üzeri için ek kontroller
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vmPolicyBuilder.detectContentUriWithoutPermission()
        }

        StrictMode.setVmPolicy(vmPolicyBuilder.build())

    }
}