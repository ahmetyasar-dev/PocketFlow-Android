package com.ahmetyasar.pocketflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.ahmetyasar.pocketflow.ui.components.PocketFlowBottomBar
import com.ahmetyasar.pocketflow.ui.navigation.PocketFlowNavGraph
import com.ahmetyasar.pocketflow.ui.theme.PocketFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketFlowTheme {
                PocketFlowApp()
            }
        }
    }
}

@Composable
fun PocketFlowApp() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            PocketFlowBottomBar(navController = navController)
        }
    ) { innerPadding ->
        PocketFlowNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}