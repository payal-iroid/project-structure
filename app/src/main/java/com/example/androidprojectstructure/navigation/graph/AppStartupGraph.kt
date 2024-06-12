package com.example.androidprojectstructure.navigation.graph

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.example.androidprojectstructure.data.source.Constants
import com.example.androidprojectstructure.navigation.SimpleNavComposeRoute
import com.example.androidprojectstructure.ux.startup.auth.signin.SignInRoute
import com.example.androidprojectstructure.ux.startup.auth.signin.SignInScreen
import com.example.androidprojectstructure.ux.startup.onboarding.splash.SplashRoute
import com.example.androidprojectstructure.ux.startup.onboarding.splash.SplashScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppStartUpGraph(
    navController: NavHostController,
    startDestination: String
) {
    val appStartDestination = when (startDestination) {
        Constants.AppScreen.START_UP -> {
            SplashRoute.routeDefinition.value
        }

        Constants.AppScreen.SIGN_IN -> {
            SignInRoute.routeDefinition.value
        }
        else -> {
            SplashRoute.routeDefinition.value
        }
    }

    NavHost(navController = navController, startDestination = appStartDestination) {
        (SplashRoute as SimpleNavComposeRoute).addNavigationRoute(this) { SplashScreen(navController) }
        SignInRoute.addNavigationRoute(this) { SignInScreen(navController) }
    }
}