package com.murattarslan.base

import android.app.Application
import com.murattarslan.core.common.StrictModeProvider
import dagger.hilt.android.HiltAndroidApp
import com.murattarslan.base.BuildConfig

@HiltAndroidApp
class BaseApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        if (BuildConfig.DEBUG)
            StrictModeProvider.enable()
    }
}