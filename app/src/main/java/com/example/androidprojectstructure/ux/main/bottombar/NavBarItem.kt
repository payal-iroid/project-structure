package com.example.androidprojectstructure.ux.main.bottombar

import androidx.annotation.StringRes
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.navigation.NavRoute
import com.example.androidprojectstructure.ux.main.home.HomeRoute
import com.example.androidprojectstructure.ux.main.settings.SettingsRoute


enum class NavBarItem(
    val unselectedIconDrawableId: Int,
    val selectedIconDrawableId: Int,
    val route: NavRoute,
    @StringRes val textResId: Int? = null,
) {
    HOME(unselectedIconDrawableId = R.drawable.ic_unselected_home, selectedIconDrawableId = R.drawable.ic_selected_home, route = HomeRoute.createRoute(), textResId = R.string.home),
    SETTINGS(unselectedIconDrawableId = R.drawable.ic_unselected_setting, selectedIconDrawableId = R.drawable.ic_selected_setting, route = SettingsRoute.createRoute(), textResId = R.string.settings);

    companion object {
        fun getNavBarItemRouteMap(): Map<NavBarItem, NavRoute> {
            return entries.associateWith { item -> item.route }
        }
    }
}

