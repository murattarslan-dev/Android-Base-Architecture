package com.murattarslan.feature.home

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.home.presentation.screen.HomeScreen
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel

fun NavGraphBuilder.addHomeGraph(navController: NavController) {
    navigation(startDestination = "home_main", route = NavigationRoutes.HOME_GRAPH) {
        composable("home_main") {
            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreen(viewModel, navController)
        }
    }
}