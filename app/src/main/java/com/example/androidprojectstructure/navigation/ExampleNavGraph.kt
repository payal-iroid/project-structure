package com.example.androidprojectstructure.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidprojectstructure.navigation.Graph.AUTH
import com.example.androidprojectstructure.navigation.Graph.MAIN
import com.example.androidprojectstructure.navigation.Graph.ROOT
import com.example.androidprojectstructure.ui.theme.AndroidProjectStructureTheme
import com.example.androidprojectstructure.ux.feature.main.MainScreen
import com.example.androidprojectstructure.ux.startup.LandingScreen
import kotlinx.coroutines.delay

/**
 * Provides Navigation graph for the application.
 * Replace Example composable with your app name ex-> GameOnNavHost
 */

@Composable
fun ExampleNavHost(
    startDestination: String,
    modifier: Modifier = Modifier,
) {

    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        route = ROOT,
        startDestination = StartUp.Splash.route,
        modifier = modifier
    ) {

        //  Splash Screen
        composable(route = StartUp.Splash.route) {
            LandingScreen()
        }

        composable(route = StartUp.OnBoarding.route) {
            /*
            * Place your boarding screen here!
            * */
        }

        //  Auth Screen
        authNavGraph(navController)

        //  Main Graph
        composable(
            route = MAIN,
        ) {
            /**
             * In this our main graph will be placed including Bottom Bar if there !
             * */
            AndroidProjectStructureTheme {
                MainScreen {
                    navigateToAuth(navController)
                }
            }
        }

    }

    LaunchedEffect(key1 = startDestination) {
        delay(2000)
        navController.popBackStack()
        navController.navigate(startDestination) {
            popUpTo(StartUp.Splash.route) { inclusive = true }
        }
    }

}

private fun navigateToAuth(navController: NavController) {
    navController.navigate(AUTH) {
        popUpTo(MAIN) { inclusive = true }
    }
}