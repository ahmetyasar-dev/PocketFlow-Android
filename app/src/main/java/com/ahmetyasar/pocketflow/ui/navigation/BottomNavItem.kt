package com.ahmetyasar.pocketflow.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    data object Home : BottomNavItem(
        route = Screen.Home.route,
        title = "Home",
        icon = Icons.Filled.Home
    )

    data object Add : BottomNavItem(
        route = Screen.Add.route,
        title = "Add",
        icon = Icons.Filled.Add
    )

    data object History : BottomNavItem(
        route = Screen.History.route,
        title = "History",
        icon = Icons.Filled.List
    )

    data object Stats : BottomNavItem(
        route = Screen.Stats.route,
        title = "Stats",
        icon = Icons.Filled.BarChart
    )
}