package com.example.nesnetanabnlproje

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val title: String, val icon: ImageVector) {
    object Home : Screen("Home", Icons.Default.Home)
    object Profile : Screen("Profile", Icons.Default.Person)
    object Cart : Screen("Cart", Icons.Default.ShoppingCart)
    object Settings : Screen("Settings", Icons.Default.Settings)
}
