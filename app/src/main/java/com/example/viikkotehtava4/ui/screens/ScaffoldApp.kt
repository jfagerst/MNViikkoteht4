package com.example.viikkotehtava4.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") { Main(navController) }
        composable(route = "info") { Info(navController) }
        composable(route = "settings") { Settings(navController) }

    }
}