package com.example.nesnetanabnlproje

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

@Composable
fun MainScreen(email: String, onLogout: () -> Unit) {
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