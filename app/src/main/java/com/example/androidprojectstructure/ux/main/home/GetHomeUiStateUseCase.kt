package com.example.androidprojectstructure.ux.main.home

import android.content.Context
import android.content.Intent
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.ux.container.ContainerActivity
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class GetHomeUiStateUseCase
@Inject constructor() {

    operator fun invoke(
        context: Context,
        @Suppress("UnusedPrivateProperty")
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): HomeUiState {
        return HomeUiState(
            onClickOContainerButton = { navigateToProfileScreen(context = context, navigate = navigate) }
        )
    }

    private fun navigateToProfileScreen(context: Context, navigate: (NavigationAction) -> Unit) {
        val intent = Intent(context, ContainerActivity::class.java)
        navigate(NavigationAction.NavigateIntent(intent = intent, finishCurrentActivity = false))
    }
}