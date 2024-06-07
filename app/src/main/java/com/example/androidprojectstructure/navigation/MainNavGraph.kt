package com.example.androidprojectstructure.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.example.androidprojectstructure.data.source.local.TestScreen
import com.example.androidprojectstructure.navigation.Graph.MAIN
import com.example.androidprojectstructure.utils.obj.Constants
import com.example.androidprojectstructure.ux.feature.home.DetailScreen
import com.example.androidprojectstructure.ux.feature.home.DetailViewModel
import com.example.androidprojectstructure.ux.feature.home.HomeScreen
import com.example.androidprojectstructure.ux.feature.home.HomeViewModel


/**
 * @param PaddingValues used to give bottom bar padding
 * @param NavigateToAuth used for changing graph
 * */
@Composable
fun MainNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues,
    navigateToAuth: () -> Unit
) {

    NavHost(
        navController = navController,
        route = MAIN,
        modifier = modifier,
        startDestination = MainScreen.Home.route,
    ) {

        composable(
            route = MainScreen.Home.route,
        ) {

            val viewModel = hiltViewModel<HomeViewModel>()

            HomeScreen(viewModel = viewModel, parentPadding = paddingValues) {
                navController.navigate(MainScreen.Home.DetailScreen.route + "/$it")
            }

        }

        composable(
            route = MainScreen.Home.DetailScreen.routeWithArgs,
            arguments = listOf(
                navArgument(MainScreen.Home.DetailScreen.args) { type = NavType.StringType },
            )
        ) {

            val viewModel = hiltViewModel<DetailViewModel>()
            DetailScreen(viewModel = viewModel) {
                navController.popBackStack()
            }

        }

        composable(
            route = MainScreen.MyGame.route,
            deepLinks = listOf(navDeepLink { uriPattern = "${Constants.APP_URI}/${MainScreen.MyGame.route}" })
        ) {

            TestScreen("My Game") {

            }

        }

        composable(route = MainScreen.Create.route) {
            TestScreen("Create Screen") {

            }
        }

        composable(route = MainScreen.Notification.route) {
            TestScreen("Notification Screen") {

            }
        }

        composable(route = MainScreen.Setting.route) {
            TestScreen("Log Out") {
                navigateToAuth()
            }
        }

    }
}


@Composable
inline fun <reified T : ViewModel> NavBackStackEntry.sharedViewModel(
    navController: NavHostController,
): T {

    /**Use this if you want to use shared viewModel*/

    val navGraphRoute = destination.parent?.route ?: return hiltViewModel()
    val parentEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return hiltViewModel(parentEntry)
}

