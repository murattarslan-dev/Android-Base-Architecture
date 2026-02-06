package com.murattarslan.base.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.murattarslan.feature.home.addHomeGraph
import com.murattarslan.feature.login.addLoginGraph
import com.murattarslan.feature.settings.addSettingsGraph


/**
 * Ana Navigasyon Grafiği.
 * Sadece ana modülleri/grafları birbirine bağlar.
 */
@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    startDestination: String
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Feature Modüllerinin Extension fonksiyonlarını burada çağırıyoruz
        addHomeGraph(navController)
        addLoginGraph(navController)
        addSettingsGraph(navController)
    }
}