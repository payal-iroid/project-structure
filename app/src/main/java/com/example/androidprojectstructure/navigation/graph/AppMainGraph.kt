@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.androidprojectstructure.navigation.graph

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.androidprojectstructure.navigation.SimpleNavComposeRoute
import com.example.androidprojectstructure.ux.main.home.HomeRoute
import com.example.androidprojectstructure.ux.main.home.HomeScreen
import com.example.androidprojectstructure.ux.main.settings.SettingsRoute
import com.example.androidprojectstructure.ux.main.settings.SettingsScreen

@Composable
fun AppMainGraph(
    navController: NavHostController
) {
    NavHost(navController = navController, startDestination = HomeRoute.routeDefinition.value) {
        (HomeRoute as SimpleNavComposeRoute).addNavigationRoute(this) { HomeScreen(navController) }
        SettingsRoute.addNavigationRoute(this) { SettingsScreen(navController) }
    }
}