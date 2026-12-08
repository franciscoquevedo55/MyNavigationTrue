package com.cuvalles.mynavigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Profile : Screen("profile/{userId}/{userName}") {
        fun createRoute(userId: String, userName: String): String {
            val encodedUserId = Uri.encode(userId)
            val encodedUserName = Uri.encode(userName)
            return "profile/$encodedUserId/$encodedUserName"
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            Home(
                onNavigationProfile = { userId, userName ->
                    navController.navigate(Screen.Profile.createRoute(userId, userName))
                }
            )
        }

        composable(
            route = Screen.Profile.route,
            arguments = listOf(
                navArgument("userId") { type = NavType.StringType },
                navArgument("userName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.let { Uri.decode(it) } ?: ""
            val userName = backStackEntry.arguments?.getString("userName")?.let { Uri.decode(it) } ?: ""

            Profile(
                userId = userId,
                userName = userName,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
