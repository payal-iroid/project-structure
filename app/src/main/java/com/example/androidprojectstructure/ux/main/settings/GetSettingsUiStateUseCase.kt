package com.example.androidprojectstructure.ux.main.settings

import android.content.Context
import android.content.Intent
import com.example.androidprojectstructure.data.source.Constants
import com.example.androidprojectstructure.data.source.local.datastore.AppPreferenceDataStore
import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.data.source.remote.repository.ApiRepository
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.navigation.NavigationAction.PopIntent.navigate
import com.example.androidprojectstructure.ux.startup.StartupActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class GetSettingsUiStateUseCase
@Inject constructor(
    private val apiRepository: ApiRepository,
    private val appPreferenceDataStore: AppPreferenceDataStore
) {

    private val apiResultFlow = MutableStateFlow<NetworkResult<ApiResponse<Any>>?>(null)

    operator fun invoke(
        context: Context,
        @Suppress("UnusedPrivateProperty")
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): SettingsUiState {
        return SettingsUiState(
            onLogoutClick = { doLogout(coroutineScope = coroutineScope) },
            apiResultFlow = apiResultFlow,
            onLogoutSuccessFully = { navigateToAuthScreen(context = context, coroutineScope = coroutineScope, navigate = navigate) }
        )
    }

    private fun doLogout(coroutineScope: CoroutineScope) {
        coroutineScope.launch {
            apiRepository.doLogout().collect {
                apiResultFlow.value = it
            }
        }
    }

    private fun navigateToAuthScreen(context: Context, coroutineScope: CoroutineScope, navigate: (NavigationAction) -> Unit) {
        coroutineScope.launch {
            val intent = Intent(context, StartupActivity::class.java)
            appPreferenceDataStore.clearAll()
            appPreferenceDataStore.saveStartUpStartDestination(Constants.AppScreen.SIGN_IN)
            navigate(NavigationAction.NavigateIntentWithFinishAffinity(intent))
        }
    }
}