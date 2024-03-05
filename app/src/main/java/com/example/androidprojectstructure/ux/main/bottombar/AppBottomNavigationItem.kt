package com.example.androidprojectstructure.ux.main.bottombar

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination

@Composable
fun <T : Enum<T>> RowScope.AppBottomNavigationItem(
    navBarItem: T,
    unselectedIconDrawableId: Int,
    selectedIconDrawableId: Int,
    selectedBarItem: Boolean,
    @StringRes textResId: Int? = null,
    text: String? = null,
    onNavItemClicked: (T) -> Unit
) {

    /**
     * you can do customisation here with NavigationBarItem here..
     * */
    NavigationBarItem(
        icon = {
            if (selectedBarItem) Image(painter = painterResource(id = selectedIconDrawableId), contentDescription = null) else Image(
                painter = painterResource(id = unselectedIconDrawableId),
                contentDescription = null
            )
        },
        label = {
            when {
                text != null -> Text(text, maxLines = 1)
                textResId != null -> Text(stringResource(textResId), maxLines = 1)
            }
        },
        selected = selectedBarItem,
        onClick = {
            onNavItemClicked(navBarItem)
        }
    )
}