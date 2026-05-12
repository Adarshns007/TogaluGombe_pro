package com.mindmatrix.togalugombe.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.TheaterComedy
import androidx.compose.ui.graphics.vector.ImageVector

/** Type-safe screen routes with associated icons for bottom navigation. */
sealed class Screen(val route: String, val icon: ImageVector? = null, val label: String = "") {
    data object Home : Screen("home", Icons.Default.Home, "Home")
    data object LiveAssist : Screen("liveassist", Icons.Default.TheaterComedy, "Stories")
    data object PuppetGallery : Screen("gallery", Icons.Default.PhotoLibrary, "Gallery")

    data object PuppetDetail : Screen("puppet/{puppetId}") {
        const val ARG = "puppetId"
        fun build(id: Long) = "puppet/$id"
    }

    data object ArtistConnect : Screen("artistconnect") // Secondary screen (reached via Home card or specialized tab)
    data object HistoryFeed : Screen("historyfeed", Icons.Default.History, "History")
    data object Settings : Screen("settings")
    data object Profile : Screen("profile", Icons.Default.Person, "Profile")
}
