package com.ahmetyasar.pocketflow.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Add : Screen("add")
    data object History : Screen("history")
    data object Stats : Screen("stats")
}