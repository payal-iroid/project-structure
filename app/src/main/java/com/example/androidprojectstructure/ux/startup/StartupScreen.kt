package com.example.androidprojectstructure.ux.startup

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import co.touchlab.kermit.Logger
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.graph.AppStartUpGraph
import com.example.androidprojectstructure.utils.ext.requireActivity

@Composable
fun StartupScreen(
    viewModel: StartupViewModel = hiltViewModel(LocalContext.current.requireActivity())
) {
    val navController = rememberNavController()

    AppStartUpGraph(navController = navController, startDestination = viewModel.startDestination)

    HandleNavigation(viewModelNav = viewModel, navController = navController)
}