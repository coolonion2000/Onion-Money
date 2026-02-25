package com.coolonion.onionmoney

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.coolonion.onionmoney.presentation.add_record.AddRecordScreen
import com.coolonion.onionmoney.presentation.home.HomeScreen
import com.coolonion.onionmoney.presentation.settings.SettingsScreen
import com.coolonion.onionmoney.ui.theme.OnionMoneyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OnionMoneyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                onNavigateToAdd = { navController.navigate("add_record") },
                                onNavigateToSettings = { navController.navigate("settings") }
                            )
                        }
                        
                        composable("add_record") {
                            AddRecordScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                        
                        composable("settings") {
                            SettingsScreen(
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
