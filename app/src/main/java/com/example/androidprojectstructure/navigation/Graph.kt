package com.example.androidprojectstructure.navigation

import com.example.androidprojectstructure.utils.alias.drawable

/*
Rule: add route name in lowercase or use snake case for longer name
*/
sealed class StartUp(val route: String) {
    data object Splash : StartUp("splash")
    object OnBoarding : StartUp("on_boarding")
}

sealed class AuthScreen(val route: String) {
    data object Registration : AuthScreen("registration")
    data object Login : AuthScreen("login")
}

sealed class MainScreen(
    val route: String,
    val title: String,
    val unSelectedIcon: Int,
    val selectedIcon: Int
) {

    data object Home : MainScreen(route = "home", title = "Home", unSelectedIcon = drawable.ic_un_selected_home, selectedIcon = drawable.ic_selected_home) {
        object DetailScreen : MainScreen(route = "detail", title = "Detail Screen", 0, 0) {
            const val args = "nameArgs"
            val routeWithArgs = "$route/{$args}"
        }
    }

    data object MyGame : MainScreen(route = "my_game", title = "My Games", unSelectedIcon = drawable.ic_un_selected_calendar, selectedIcon = drawable.ic_selected_calendar) {
        data object Chat : MainScreen(route = "message", title = "Group Chat", 0, 0)
    }

    data object Create : MainScreen(route = "create", "Create", unSelectedIcon = drawable.pw_hide, selectedIcon = drawable.pw_visible)
    data object Notification : MainScreen(route = "notification", title = "Notification", unSelectedIcon = drawable.ic_un_selected_notification, selectedIcon = drawable.ic_selected_notification)
    data object Setting : MainScreen(route = "setting", title = "Setting", unSelectedIcon = drawable.ic_un_selected_setting, selectedIcon = drawable.ic_selected_setting)

}

sealed class SettingScreen(val route: String, val title: String? = null) {
    data object EditProfile : SettingScreen("edit_profile")
    data object HomeCourts : SettingScreen("home_courts") {
        data object HomeCourtPlayerListScreen : SettingScreen("home_courts_player_list") {
            const val courtId = "courtNumber"
            const val courtName = "courtName"
            val routeWithArgs = "$route/{$courtId}/{$courtName}"
        }
    }
}


object Graph {
    const val ROOT = "root"
    const val AUTH = "auth_graph"
    const val MAIN = "main_graph"
}