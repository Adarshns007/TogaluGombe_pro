package com.mindmatrix.togalugombe.presentation.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.mindmatrix.togalugombe.presentation.screens.artistconnect.ArtistConnectScreen
import com.mindmatrix.togalugombe.presentation.screens.gallery.PuppetDetailScreen
import com.mindmatrix.togalugombe.presentation.screens.gallery.PuppetGalleryScreen
import com.mindmatrix.togalugombe.presentation.screens.historyfeed.HistoryFeedScreen
import com.mindmatrix.togalugombe.presentation.screens.home.HomeScreen
import com.mindmatrix.togalugombe.presentation.screens.liveassist.LiveAssistScreen
import com.mindmatrix.togalugombe.presentation.screens.settings.SettingsScreen
import com.mindmatrix.togalugombe.presentation.theme.BgDeepNavy
import com.mindmatrix.togalugombe.presentation.theme.GoldPremium

@Composable
fun AppNavGraph() {
    val nav = rememberNavController()
    
    val bottomNavScreens = listOf(
        Screen.Home,
        Screen.LiveAssist,
        Screen.PuppetGallery,
        Screen.HistoryFeed,
        Screen.Profile
    )

    Scaffold(
        bottomBar = {
            val navBackStackEntry by nav.currentBackStackEntryAsState()
            val currentDestination = navBackStackEntry?.destination
            
            // Only show bottom bar on top-level screens
            if (bottomNavScreens.any { it.route == currentDestination?.route }) {
                NavigationBar(
                    containerColor = BgDeepNavy,
                    tonalElevation = 8.dp
                ) {
                    bottomNavScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon!!, contentDescription = null) },
                            label = { Text(screen.label) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                            onClick = {
                                nav.navigate(screen.route) {
                                    popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = GoldPremium,
                                selectedTextColor = GoldPremium,
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray,
                                indicatorColor = GoldPremium.copy(alpha = 0.1f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = nav,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn() + slideInHorizontally { it } },
            exitTransition = { fadeOut() + slideOutHorizontally { -it } },
            popEnterTransition = { fadeIn() + slideInHorizontally { -it } },
            popExitTransition = { fadeOut() + slideOutHorizontally { it } }
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onLiveAssist    = { nav.navigate(Screen.LiveAssist.route) },
                    onGallery       = { nav.navigate(Screen.PuppetGallery.route) },
                    onArtistConnect = { nav.navigate(Screen.ArtistConnect.route) },
                    onHistory       = { nav.navigate(Screen.HistoryFeed.route) },
                    onSettings      = { nav.navigate(Screen.Settings.route) }
                )
            }
            composable(Screen.LiveAssist.route) { LiveAssistScreen(onBack = { nav.popBackStack() }) }
            composable(Screen.PuppetGallery.route) {
                PuppetGalleryScreen(
                    onBack = { nav.popBackStack() },
                    onPuppetClick = { id -> nav.navigate(Screen.PuppetDetail.build(id)) }
                )
            }
            composable(
                route = Screen.PuppetDetail.route,
                arguments = listOf(navArgument(Screen.PuppetDetail.ARG) { type = NavType.LongType })
            ) {
                PuppetDetailScreen(onBack = { nav.popBackStack() })
            }
            composable(Screen.ArtistConnect.route) { ArtistConnectScreen(onBack = { nav.popBackStack() }) }
            composable(Screen.HistoryFeed.route) { HistoryFeedScreen(onBack = { nav.popBackStack() }) }
            composable(Screen.Settings.route) { SettingsScreen(onBack = { nav.popBackStack() }) }
            composable(Screen.Profile.route) { ProfileScreen() }
        }
    }
}

@Composable
fun ProfileScreen() {
    Surface(modifier = Modifier.fillMaxSize(), color = BgDeepNavy) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Default.Person, null, modifier = Modifier.size(100.dp), tint = GoldPremium)
            Spacer(Modifier.height(16.dp))
            Text("User Profile", style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text("Culture Enthusiast", color = Color.Gray)
        }
    }
}
