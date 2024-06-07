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


/**
 * @param PaddingValues used to give bottom bar padding
 * @param NavigateToAuth used for changing graph*/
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
        startDestination = MainScreen.Home.route,
    ) {

        composable(
            route = MainScreen.Home.route,
        ) {
            TestScreen("Home Screen") {
                navController.navigate(MainScreen.MyGame.route)
            }
        }

        composable(
            route = MainScreen.MyGame.route,
            deepLinks = listOf(navDeepLink { uriPattern = "${Constants.APP_URI}/${MainScreen.MyGame.route}" })
        ) {
            TestScreen("Log Out") {
                navigateToAuth()
            }
        }

        composable(route = MainScreen.Create.route) {

        }

        composable(route = MainScreen.Notification.route) {

        }

        composable(route = MainScreen.Setting.route) {

        }

        composable(route = SettingScreen.EditProfile.route) {

        }

        composable(route = SettingScreen.HomeCourts.route) {

        }

        composable(
            route = SettingScreen.HomeCourts.HomeCourtPlayerListScreen.routeWithArgs,
            arguments = listOf(
                navArgument(SettingScreen.HomeCourts.HomeCourtPlayerListScreen.courtId) { type = NavType.IntType },
                navArgument(SettingScreen.HomeCourts.HomeCourtPlayerListScreen.courtName) { type = NavType.StringType },
            )
        ) {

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

