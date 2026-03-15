package com.ahmetyasar.pocketflow.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ahmetyasar.pocketflow.ui.screens.add.AddTransactionScreen
import com.ahmetyasar.pocketflow.ui.screens.history.HistoryScreen
import com.ahmetyasar.pocketflow.ui.screens.home.HomeScreen
import com.ahmetyasar.pocketflow.ui.screens.stats.StatsScreen

@Composable
fun PocketFlowNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen()
        }

        composable(route = Screen.Add.route) {
            AddTransactionScreen()
        }

        composable(route = Screen.History.route) {
            HistoryScreen()
        }

        composable(route = Screen.Stats.route) {
            StatsScreen()
        }
    }
}