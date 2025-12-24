package com.halimchoukani.aquacarenour.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import com.halimchoukani.aquacarenour.R

sealed class Screen(val route: String, val title: String, val icon: Int) {
    object Home : Screen("home", "Home", R.drawable.home)
    object History : Screen("history", "History", R.drawable.history)
    object Settings : Screen("settings", "Settings", R.drawable.settings)
}

val navigationItems = listOf(
    Screen.Home,
    Screen.History,
    Screen.Settings
)
