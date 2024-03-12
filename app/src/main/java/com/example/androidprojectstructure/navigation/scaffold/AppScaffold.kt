@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.androidprojectstructure.navigation.scaffold

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import co.touchlab.kermit.Logger

/**
 * This scaffold will be updated based on requirement
 * */
@Composable
fun AppScaffold(
    modifier: Modifier = Modifier,
    topAppBar: @Composable (() -> Unit)? = null,
    navBarData: AppNavBarData? = null,
    scrollBehavior: TopAppBarScrollBehavior? = TopAppBarDefaults.pinnedScrollBehavior(), //set scrollbar behaviour based on your requirement.
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            topAppBar?.let {
                TopAppBar(
                    title = it,
                    scrollBehavior = scrollBehavior
                )
            }
        },
        modifier = modifier,
        bottomBar = navBarData?.bottomBar() ?: {}
    ) { innerPadding ->
        AppScaffoldContentWrapper(innerPadding, navBarData, content)
    }
}

@Composable
private fun AppScaffoldContentWrapper(
    innerPadding: PaddingValues,
    navBarData: AppNavBarData? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    Box(modifier = Modifier.padding(innerPadding)) {
        when (navBarData?.appNavBarType) {
            AppNavBarType.NAV_BAR -> {
                // Content with NavigationRail
                Logger.e("AppScaffoldContentWrapper - Nav bar items")
                Row {
                    content(innerPadding)
                    navBarData.bottomBar().invoke()
                }
            }

            else -> {
                // Content
                Logger.e("AppScaffoldContentWrapper - Else called")
                content(innerPadding)
            }
        }
    }
}