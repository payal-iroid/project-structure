package com.example.androidprojectstructure.ux.startup.auth.signin

import android.content.Context
import android.content.Intent
import com.example.androidprojectstructure.ux.main.MainActivity
import com.example.androidprojectstructure.data.source.local.datastore.AppPreferenceDataStore
import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.data.source.remote.repository.ApiRepository
import com.example.androidprojectstructure.model.domain.request.signin.SignInRequest
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import com.example.androidprojectstructure.navigation.NavigationAction
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class GetSignInUiStateUseCase
@Inject constructor(
    private val apiRepository: ApiRepository,
    private val appPreferenceDataStore: AppPreferenceDataStore
) {

    private val emailFlow = MutableStateFlow("")
    private val emailErrorFlow = MutableStateFlow<String?>(null)
    private val passwordFlow = MutableStateFlow("")
    private val passwordErrorFlow = MutableStateFlow<String?>(null)
    private val apiResultFlow = MutableStateFlow<NetworkResult<ApiResponse<UserAuthResponseData>>?>(null)


    operator fun invoke(
        context: Context,
        coroutineScope: CoroutineScope,
        navigate: (NavigationAction) -> Unit,
    ): SignInUiState {
        return SignInUiState(
            emailFlow = emailFlow,
            emailErrorFlow = emailErrorFlow,
            onEmailValueChange = { emailFlow.value = it; emailErrorFlow.value = null },
            passwordFlow = passwordFlow,
            passwordErrorFlow = passwordErrorFlow,
            onPasswordValChange = { passwordFlow.value = it; passwordErrorFlow.value = null },
            apiResultFlow = apiResultFlow,
            onSignInClick = { doLogin(coroutineScope) },
            onSignInSuccessfully = { storeResponseToDataStore(context = context, coroutineScope = coroutineScope, navigate = navigate, userAuthResponseData = it) }
        )
    }

    private fun doLogin(coroutineScope: CoroutineScope) {
        if (isSingInInfoValid()) {
            makeSignInReq(coroutineScope)
        }
    }

    private fun isSingInInfoValid(): Boolean {
        var validInfo = true

        if (emailFlow.value.isBlank()) {
            emailErrorFlow.value = "Enter Email"
            validInfo = false
        } else {
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(emailFlow.value).matches()) {
                emailErrorFlow.value = "Enter valid email"
                validInfo = false
            }
        }

        if (passwordFlow.value.isBlank()) {
            passwordErrorFlow.value = "Enter password"
        } else {
            if (passwordFlow.value.length < 8) {
                passwordErrorFlow.value = "Enter valid password with more then 8 or more char"
            }
        }

        return validInfo
    }

    private fun makeSignInReq(coroutineScope: CoroutineScope) {
        val signInRequest = SignInRequest(
            email = emailFlow.value, password = passwordFlow.value, roles = 1
        )
        callSignInAPI(signInRequest, coroutineScope)
    }

    private fun callSignInAPI(signInRequest: SignInRequest, coroutineScope: CoroutineScope) {
        coroutineScope.launch {
            apiRepository.doLogin(signInRequest).collect {
                apiResultFlow.value = it
            }
        }
    }

    private fun storeResponseToDataStore(context: Context, coroutineScope: CoroutineScope, navigate: (NavigationAction) -> Unit, userAuthResponseData: UserAuthResponseData?) {
        coroutineScope.launch {
            userAuthResponseData?.let {
                appPreferenceDataStore.saveUserData(it)
                appPreferenceDataStore.saveUserAuthData(it.auth)
            }

            navigateToHomeScreen(context = context, navigate = navigate)
        }
    }

    //place navigation name perfectly, it should be match with your screen.
    private fun navigateToHomeScreen(context: Context, navigate: (NavigationAction) -> Unit) {
        val intent = Intent(context, MainActivity::class.java)
        navigate(NavigationAction.NavigateIntent(intent = intent, finishCurrentActivity = true))
    }
}