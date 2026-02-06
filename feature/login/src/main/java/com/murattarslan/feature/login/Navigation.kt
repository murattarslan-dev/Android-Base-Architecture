package com.murattarslan.feature.login

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.login.presentation.screen.LoginScreen
import com.murattarslan.feature.login.presentation.screen.RegisterScreen

fun NavGraphBuilder.addLoginGraph(navController: NavController) {
    navigation(startDestination = LocalRoutes.LOGIN_MAIN, route = NavigationRoutes.LOGIN_GRAPH) {
        composable(LocalRoutes.LOGIN_MAIN) {
            LoginScreen(hiltViewModel(), navController)
        }
        composable(
            route = "${LocalRoutes.REGISTER_MAIN}?inviteCode={inviteCode}",
            arguments = listOf(
                navArgument("inviteCode") {
                    type = NavType.StringType
                    nullable = true
                }
            ),
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "ortak://register.*"
                },
                navDeepLink {
                    uriPattern = "ortak://register?inviteCode={inviteCode}"
                }
            )) { backStackEntry ->
            val inviteCode = backStackEntry.arguments?.getString("inviteCode")
            RegisterScreen(navController, hiltViewModel(), inviteCode)
        }
    }
}

object LocalRoutes {
    const val LOGIN_MAIN = "login"
    const val REGISTER_MAIN = "register"
}