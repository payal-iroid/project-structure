package com.example.androidprojectstructure.ux.feature.main.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.androidprojectstructure.navigation.MainScreen
import com.example.androidprojectstructure.ui.theme.Grey6667
import com.example.androidprojectstructure.ui.theme.primaryGreen
import com.gameon.mobile.app.utils.ifTrue
import timber.log.Timber


@Composable
fun BottomNavBarComponent(
    navController: NavHostController,
    screens: List<MainScreen>
) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomSheetIn = listOf(
        //Define your screen in which you want to show bottom bar
        MainScreen.Home,
        MainScreen.MyGame,
        MainScreen.Setting,
        MainScreen.Notification
    )

    showBottomSheetIn.any { it.route == currentDestination?.route }.ifTrue {
        AnimatedVisibility(visible = it, enter = fadeIn(), exit = fadeOut()) {
            BottomBarComponent(
                navController = navController,
                currentDestination = currentDestination,
                screens = screens
            )
        }
    }
}


@Composable
fun BottomBarComponent(
    navController: NavHostController,
    currentDestination: NavDestination?,
    screens: List<MainScreen>
) {

    BottomAppBar(
        modifier = Modifier
            .fillMaxWidth(),
        containerColor = Color.White
    ) {

        currentDestination?.apply {
            screens.forEach { screen ->
                NavigationBarItem(
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = primaryGreen,
                        unselectedIconColor = Grey6667,
                        indicatorColor = Transparent
                    ),
                    selected = isSelected(screen).first,
                    onClick = { navigate(navController, screen) },
                    icon = {
                        Box(
                            modifier = Modifier
                                .wrapContentSize(),
                            contentAlignment = Alignment.BottomCenter
                        ) {
                            Column(
                                modifier = Modifier
                                    .wrapContentSize()
                                    .padding(top = 26.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Image(
                                    painterResource(id = isSelected(screen).second),
                                    contentDescription = screen.title,
                                )
                                Text(
                                    text = screen.title,
                                    fontSize = 12.sp,
                                    textAlign = TextAlign.Center,
                                    fontFamily = FontFamily.SansSerif,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    },
                )
            }
        }
    }
}


private fun NavDestination?.isSelected(screen: MainScreen): Pair<Boolean, Int> {
    /* This function is to toggle selected|un-selected icons and boolean value */
    val isSelected = this?.hierarchy?.any { it.route == screen.route } == true
    val icon = if (isSelected) screen.selectedIcon else screen.unSelectedIcon
    return Pair(isSelected, icon)
}

private fun navigate(navController: NavHostController, screen: MainScreen) {
    /* This function used for navigating to other screen */
    Timber.d(screen.route)
    navController.navigate(screen.route) {
        popUpTo(navController.graph.startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
