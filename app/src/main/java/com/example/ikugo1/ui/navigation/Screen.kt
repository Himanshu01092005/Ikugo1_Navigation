package com.example.ikugo1.ui.navigation


sealed class Screen(val route: String) {
    data object Home : Screen("home_screen")
    data object OnGrid : Screen("on_grid_screen")
    data object OffGrid : Screen("off_grid_screen")
    data object AR : Screen("ar_screen")
}