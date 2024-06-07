package com.example.androidprojectstructure.navigation

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.example.androidprojectstructure.data.source.local.TestScreen
import com.example.androidprojectstructure.navigation.Graph.AUTH
import com.example.androidprojectstructure.navigation.Graph.MAIN
import com.example.androidprojectstructure.ui.theme.AndroidProjectStructureTheme
import com.example.androidprojectstructure.ux.startup.auth.login.LoginScreen
import com.example.androidprojectstructure.ux.startup.auth.login.LoginViewModel


fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    navigation(
        route = AUTH,
        startDestination = AuthScreen.Login.route,
    ) {

        composable(
            route = AuthScreen.Login.route,
        ) {

            val viewModel = hiltViewModel<LoginViewModel>()
            AndroidProjectStructureTheme {
                LoginScreen(viewModel = viewModel) {
                    navigateToMain(navController)
                }
            }

        }

        composable(route = AuthScreen.Registration.route) {
            TestScreen("Registration Screen") {
                navigateToMain(navController)
            }
        }

    }

}

private fun navigateToMain(navController: NavController) {
    navController.navigate(MAIN) {
        popUpTo(AUTH) { inclusive = true }
    }
}