
package com.example.showspotter.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.material3.*

@Composable
fun HomeScreen(navController: NavController) {
    Button(onClick = { navController.navigate("trailer") }) {
        Text("Watch Trailer")
    }
}
