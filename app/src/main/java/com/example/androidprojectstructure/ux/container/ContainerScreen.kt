package com.example.androidprojectstructure.ux.container

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.graph.AppContainerGraph
import com.example.androidprojectstructure.utils.ext.requireActivity

@Composable
fun ContainerScreen(
    viewModel: ContainerViewModel = hiltViewModel(LocalContext.current.requireActivity())
) {
    val navController = rememberNavController()

    AppContainerGraph(navController)

    HandleNavigation(viewModelNav = viewModel, navController = navController)
}