package com.halimchoukani.aquacarenour.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: WaterViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val userProfile by viewModel.userProfile.collectAsState()

    // Show Splash/Onboarding if profile doesn't exist
    if (userProfile == null) {
        SplashScreen(onProfileSaved = { gender, age, weight, goal ->
            viewModel.saveProfile(gender, age, weight, goal)
        })
    } else {
        Scaffold(
            topBar = {
                Column {
                    TopAppBar(
                        title = { Text("AquaCare") }
                    )
                    TabRow(
                        selectedTabIndex = navigationItems.indexOfFirst { it.route == currentRoute }.coerceAtLeast(0)
                    ) {
                        navigationItems.forEach { screen ->
                            Tab(
                                selected = currentRoute == screen.route,
                                onClick = {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                text = { Text(screen.title) },
                                icon = { Icon(painter = painterResource(screen.icon), contentDescription = null) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(viewModel)
                }
                composable(Screen.History.route) {
                    HistoryScreen(viewModel)
                }
                composable(Screen.Settings.route) {
                    SettingsScreen(viewModel)
                }
            }
        }
    }
}
