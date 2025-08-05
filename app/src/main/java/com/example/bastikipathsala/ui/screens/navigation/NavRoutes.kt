package com.example.bastikipathsala.ui.screens.navigation

sealed class NavRoutes(val route: String) {
    object Home : NavRoutes("Home")
    object Form : NavRoutes("Form")
    object About : NavRoutes("About")
}