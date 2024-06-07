package com.example.androidprojectstructure.ux.feature.main

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.androidprojectstructure.navigation.MainNavGraph
import com.example.androidprojectstructure.navigation.MainScreen
import com.example.androidprojectstructure.ux.feature.main.component.BottomNavBarComponent


@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    navigateToAuth: () -> Unit,
) {

    val navController: NavHostController = rememberNavController()

    Scaffold(
        modifier = modifier,
        bottomBar = {
            BottomNavBarComponent(
                navController = navController,
                screens = screens
            )
        },
    ) { paddingValue ->

        MainNavGraph(
            navController = navController,
            modifier = modifier,
            paddingValues = paddingValue,
            navigateToAuth = navigateToAuth
        )

    }
}


val screens = listOf(
    MainScreen.Home,
    MainScreen.MyGame,
    MainScreen.Create,
    MainScreen.Notification,
    MainScreen.Setting,
)