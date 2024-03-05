package com.example.androidprojectstructure.ux.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import co.touchlab.kermit.Logger
import com.example.androidprojectstructure.navigation.HandleNavBarNavigation
import com.example.androidprojectstructure.navigation.graph.AppMainGraph
import com.example.androidprojectstructure.navigation.scaffold.AppNavBarData
import com.example.androidprojectstructure.navigation.scaffold.AppNavBarType
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.utils.ext.requireActivity
import com.example.androidprojectstructure.ux.main.bottombar.AppNavigationBar
import com.example.androidprojectstructure.ux.main.bottombar.NavBarItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Composable
fun MainScreen(
    viewModel: MainViewModel = hiltViewModel(LocalContext.current.requireActivity())
) {
    val navController = rememberNavController()
    val currBackStackState by navController.currentBackStackEntryAsState()
    val currDestination = currBackStackState?.destination
    AppScaffold(
        navBarData = AppNavBarData(
            //currently here we passed bottom bar directly you can pass based on size as well. like below
            //val windowSize = activity.rememberWindowSize()
            //appNavBarType = AppNavBarType.byWindowSize(windowSize),
            appNavBarType = AppNavBarType.NAV_BAR,
            navBar = {
                //Todo pass your bottom bar composable here with proper navigation handling, if you don't want to use this
                AppNavigationBar(
                    currDestination = currDestination,
                    onNavItemClicked = { viewModel.onNavBarItemSelected(it) }
                )
            }
        )
    ) {
        AppMainGraph(navController = navController)
    }

    HandleNavBarNavigation(viewModelNavBar = viewModel, navController = navController)
}