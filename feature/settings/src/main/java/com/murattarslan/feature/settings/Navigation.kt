package com.murattarslan.feature.settings

import android.annotation.SuppressLint
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.murattarslan.core.common.base.BaseActivity
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.settings.presentation.viewmodel.SettingsViewModel
import com.murattarslan.feature.settings.presentation.screen.SettingsScreen

@SuppressLint("ContextCastToActivity")
fun NavGraphBuilder.addSettingsGraph(navController: NavController) {
    navigation(startDestination = "settings_main", route = NavigationRoutes.SETTINGS_GRAPH) {
        composable("settings_main") {
            val viewModel: SettingsViewModel = hiltViewModel(LocalContext.current as BaseActivity)
            SettingsScreen(viewModel, navController)
        }
    }
}