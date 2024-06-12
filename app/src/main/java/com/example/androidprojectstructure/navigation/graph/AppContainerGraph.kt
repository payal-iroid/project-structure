@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.androidprojectstructure.navigation.graph

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.androidprojectstructure.navigation.SimpleNavComposeRoute
import com.example.androidprojectstructure.ux.container.edit.EditProfileRoute
import com.example.androidprojectstructure.ux.container.edit.EditProfileScreen
import com.example.androidprojectstructure.ux.container.profile.ProfileRoute
import com.example.androidprojectstructure.ux.container.profile.ProfileScreen
import com.example.androidprojectstructure.ux.main.home.HomeRoute
import com.example.androidprojectstructure.ux.main.home.HomeScreen
import com.example.androidprojectstructure.ux.main.settings.SettingsRoute
import com.example.androidprojectstructure.ux.main.settings.SettingsScreen


@Composable
fun AppContainerGraph(
    navController: NavHostController
) {
    NavHost(navController = navController, startDestination = ProfileRoute.routeDefinition.value) {
        (ProfileRoute as SimpleNavComposeRoute).addNavigationRoute(this) { ProfileScreen(navController) }
        EditProfileRoute.addNavigationRoute(this) { EditProfileScreen(navController = navController) }
    }
}