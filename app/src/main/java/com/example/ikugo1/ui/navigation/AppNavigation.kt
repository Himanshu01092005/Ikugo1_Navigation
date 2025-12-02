package com.example.ikugo1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ikugo1.ui.screens.ar.ArScreen
import com.example.ikugo1.ui.screens.home.HomeScreen
import com.example.ikugo1.ui.screens.offgrid.OffGridScreen
import com.example.ikugo1.ui.screens.ongrid.OnGridScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        // Home
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToOnGrid = { navController.navigate(Screen.OnGrid.route) },
                onNavigateToOffGrid = { navController.navigate(Screen.OffGrid.route) }
            )
        }

        // Screen A (On Grid)
        composable(Screen.OnGrid.route) {
            OnGridScreen(
                onNavigateToAR = { navController.navigate(Screen.AR.route) }
            )
        }

        // Screen B (Off Grid)
        composable(Screen.OffGrid.route) {
            OffGridScreen(
                onNavigateToAR = { navController.navigate(Screen.AR.route) }
            )
        }

        // Screen C (AR)
        composable(Screen.AR.route) {
            ArScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}