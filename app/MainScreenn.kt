@file:JvmName("MainScreenKt")

package com.example.nesnetanabnlproje

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun MainScreenn(email: String, onLogout: () -> Unit) {
    var selectedScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(selectedScreen) { selectedScreen = it }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedScreen) {
                is Screen.Home -> HomeScreen()
                is Screen.Profile -> ProfileScreen(email, onLogout)
                is Screen.Cart -> CartScreen()
                is Screen.Settings -> SettingsScreen()
            }
        }
    }
}