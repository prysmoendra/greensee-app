package com.example.greensee.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.greensee.ui.dashboard.DashboardScreen
import com.example.greensee.ui.datatable.DataTableScreen
import com.example.greensee.ui.onboarding.SplashScreen
import com.example.greensee.ui.onboarding.WalkthroughScreen
import com.example.greensee.utils.PreferenceManager
import dagger.hilt.android.EntryPointAccessors

/**
 * Main navigation component for GreenSee app
 * Handles onboarding flow and main app navigation
 */
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    var showOnboarding by remember { mutableStateOf(true) }
    
    // Check if first launch using PreferenceManager
    LaunchedEffect(Unit) {
        try {
            // Get PreferenceManager from Hilt
            val context = navController.context
            val entryPoint = EntryPointAccessors.fromApplication(
                context.applicationContext,
                PreferenceManagerEntryPoint::class.java
            )
            val preferenceManager = entryPoint.preferenceManager()
            
            showOnboarding = preferenceManager.isFirstLaunch()
        } catch (e: Exception) {
            // If we can't access PreferenceManager, show onboarding
            showOnboarding = true
        }
    }
    
    NavHost(
        navController = navController,
        startDestination = if (showOnboarding) "splash" else "main"
    ) {
        composable("splash") {
            SplashScreen {
                navController.navigate("walkthrough")
            }
        }
        
        composable("walkthrough") {
            WalkthroughScreen {
                // Set first launch to false
                try {
                    val context = navController.context
                    val entryPoint = EntryPointAccessors.fromApplication(
                        context.applicationContext,
                        PreferenceManagerEntryPoint::class.java
                    )
                    val preferenceManager = entryPoint.preferenceManager()
                    preferenceManager.setFirstLaunchCompleted()
                } catch (e: Exception) {
                    // Handle error silently
                }
                
                showOnboarding = false
                navController.navigate("main") {
                    popUpTo("splash") { inclusive = true }
                }
            }
        }
        
        composable("main") {
            MainAppNavigation(modifier = modifier)
        }
    }
}

@Composable
private fun MainAppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                
                listOf(
                    NavigationItem(
                        route = "dashboard",
                        icon = Icons.Default.Home,
                        label = "Dashboard"
                    ),
                    NavigationItem(
                        route = "data",
                        icon = Icons.Default.List,
                        label = "Data"
                    )
                ).forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = modifier.padding(innerPadding)
        ) {
            composable("dashboard") {
                DashboardScreen()
            }
            composable("data") {
                DataTableScreen()
            }
        }
    }
}

data class NavigationItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

// Entry point for accessing PreferenceManager from navigation
@dagger.hilt.EntryPoint
@dagger.hilt.InstallIn(dagger.hilt.components.SingletonComponent::class)
interface PreferenceManagerEntryPoint {
    fun preferenceManager(): PreferenceManager
}
