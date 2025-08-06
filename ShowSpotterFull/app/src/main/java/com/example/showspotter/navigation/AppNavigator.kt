
package com.example.showspotter.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.showspotter.screens.HomeScreen
import com.example.showspotter.screens.LoginScreen
import com.example.showspotter.screens.TrailerScreen

@Composable
fun AppNavigator() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("home") { HomeScreen(navController) }
        composable("trailer") { TrailerScreen() }
    }
}
