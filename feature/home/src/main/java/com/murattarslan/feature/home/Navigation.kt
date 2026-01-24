package com.murattarslan.feature.home

import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import androidx.navigation.navigation
import com.murattarslan.core.ui.NavigationRoutes
import com.murattarslan.feature.home.presentation.screen.HomeScreen
import com.murattarslan.feature.home.presentation.screen.HomeScreenDetail
import com.murattarslan.feature.home.presentation.viewmodel.HomeViewModel

fun NavGraphBuilder.addHomeGraph(navController: NavController) {
    navigation(startDestination = "home_main", route = NavigationRoutes.HOME_GRAPH) {
        composable("home_main") {
            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreen(viewModel)
        }

        composable(
            route = "home_detail/{itemId}?name={name}", // {itemId} zorunlu, {name} opsiyonel
            arguments = listOf(
                navArgument("itemId") { type = NavType.StringType },
                navArgument("name") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = "Bilinmeyen Ürün"
                }
            ),
            // 2. DEEPLINK (Derin Link)
            // Kullanıcı dışarıdan "myapp://home/detail/123" ile bu ekrana gelebilir.
            deepLinks = listOf(
                navDeepLink {
                    uriPattern = "myapp://home/detail/{itemId}"
                }
            )
        ) { backStackEntry ->
            // ViewModel'e bu argumentleri inject edebiliriz (SavedStateHandle ile)
            // veya manuel olarak buradan alabiliriz:
            val itemId = backStackEntry.arguments?.getString("itemId")
            val name = backStackEntry.arguments?.getString("name")

            val viewModel: HomeViewModel = hiltViewModel()
            HomeScreenDetail(viewModel, navController)
        }
    }
}