package com.example.androidprojectstructure.ux.main.bottombar

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy

@Composable
fun AppNavigationBar(
    currDestination: NavDestination?,
    onNavItemClicked: (NavBarItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        NavigationBar {
            currDestination?.apply {
                NavBarItem.entries.forEach { item ->
                    AppBottomNavigationItem(
                        navBarItem = item,
                        unselectedIconDrawableId = item.unselectedIconDrawableId,
                        selectedIconDrawableId = item.selectedIconDrawableId,
                        selectedBarItem = isSelected(item),
                        textResId = item.textResId
                    ) { onNavItemClicked(it) }
                }
            }
        }
    }
}

private fun NavDestination?.isSelected(navBarItem: NavBarItem): Boolean {
    return this?.hierarchy?.any { it.route == navBarItem.route.value } == true
}