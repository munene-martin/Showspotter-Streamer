
package com.example.showspotter.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.material3.Button
import androidx.compose.material3.Text

@Composable
fun LoginScreen(navController: NavController) {
    Button(onClick = { navController.navigate("home") }) {
        Text("Login (Simulated)")
    }
}
