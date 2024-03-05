package com.example.androidprojectstructure.ux.startup.onboarding.splash

import android.content.Context
import android.content.Intent
import com.example.androidprojectstructure.data.source.local.datastore.AppPreferenceDataStore
import com.example.androidprojectstructure.navigation.NavigationAction
import com.example.androidprojectstructure.ux.main.MainActivity
import com.example.androidprojectstructure.ux.startup.auth.signin.SignInRoute
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

class GetSplashUiStateUseCase
@Inject constructor(
    private val appPreferenceDataStore: AppPreferenceDataStore
) {
    operator fun invoke(
        context: Context,
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): SplashUiState {

        //move to sign in screen from splash
        navigateToNextScreen(context = context, navigate = navigate, coroutineScope = coroutineScope)

        return SplashUiState()
    }

    private fun navigateToNextScreen(context: Context, navigate: (NavigationAction) -> Unit, coroutineScope: CoroutineScope) {
        coroutineScope.launch {
            delay(1000)

            //check if we already logged in or not with the help of sign-in data..
            //you manage you other flow here as well like where to move based on requirement
            if (appPreferenceDataStore.getUserData() != null) {
                val intent = Intent(context, MainActivity::class.java)
                navigate(NavigationAction.NavigateIntent(intent = intent, finishCurrentActivity = true))
            } else {
                // navigate(NavigationAction.Navigate(SignInRoute.createRoute())) //use this function if you want to keep previous screen
                navigate(NavigationAction.PopAndNavigate(SignInRoute.createRoute())) //use this function if you don't want to keep previous screen
            }
        }
    }
}