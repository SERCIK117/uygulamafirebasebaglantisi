class BottomNavItempackage com.example.nesnetanabnlproje

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val title: String, val icon: ImageVector, val route: String) {
    object Home : BottomNavItem("Ana Sayfa", Icons.Default.Home, "home")
    object Profile : BottomNavItem("Profil", Icons.Default.Person, "profile")
    object Settings : BottomNavItem("Ayarlar", Icons.Default.Settings, "settings")
} {
}