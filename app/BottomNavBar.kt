package com.example.nesnetanabnlproje

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigationBar(selected: Screen, onItemSelected: (Screen) -> Unit) {
    NavigationBar {
        listOf(
            Screen.Home, Screen.Profile, Screen.Cart, Screen.Settings
        ).forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title
