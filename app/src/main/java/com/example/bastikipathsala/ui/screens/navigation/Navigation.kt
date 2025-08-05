package com.example.bastikipathsala.ui.screens.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bastikipathsala.ui.screens.aboutscreen.AboutScreen
import com.example.bastikipathsala.ui.screens.formscreen.FormScreen
import com.example.bastikipathsala.ui.screens.homescreen.HomeScreen


@Composable
fun Navigation(
    navController: NavHostController,
) {
    NavHost(startDestination = NavRoutes.Home.route,
        navController = navController) {
        composable(NavRoutes.Home.route) {
            HomeScreen(navController)
        }
        composable(NavRoutes.Form.route) {
            FormScreen(navController)
        }
        composable(NavRoutes.About.route) {
            AboutScreen(navController)
        }
    }
}