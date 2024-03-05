package com.example.androidprojectstructure.ux.main.settings

import android.content.Context
import android.content.Intent
import com.example.androidprojectstructure.data.source.Constants
import com.example.androidprojectstructure.data.source.local.datastore.AppPreferenceDataStore
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.ux.startup.StartupActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import javax.inject.Inject

class GetSettingsUiStateUseCase
@Inject constructor(
    private val appPreferenceDataStore: AppPreferenceDataStore
) {

    operator fun invoke(
        context: Context,
        @Suppress("UnusedPrivateProperty")
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): SettingsUiState {
        return SettingsUiState(
            onLogoutClick = { doLogout(context = context, coroutineScope = coroutineScope, navigate = navigate) }
        )
    }

    private fun doLogout(context: Context, coroutineScope: CoroutineScope, navigate: (NavigationAction) -> Unit) {
        coroutineScope.launch {
            val intent = Intent(context, StartupActivity::class.java)
            appPreferenceDataStore.clearAll()
            appPreferenceDataStore.saveStartUpStartDestination(Constants.AppScreen.SIGN_IN)
            navigate(NavigationAction.NavigateIntentWithFinishAffinity(intent))
        }
    }
}