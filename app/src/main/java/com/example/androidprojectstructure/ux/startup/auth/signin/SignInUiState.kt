package com.example.androidprojectstructure.ux.startup.auth.signin

import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SignInUiState(
    //Data
    val emailFlow: StateFlow<String> = MutableStateFlow(""),
    val emailErrorFlow: StateFlow<String?> = MutableStateFlow(null),
    val onEmailValueChange: (String) -> Unit = {},

    val passwordFlow: StateFlow<String> = MutableStateFlow(""),
    val passwordErrorFlow: StateFlow<String?> = MutableStateFlow(null),
    val onPasswordValChange: (String) -> Unit = {},

    //Api response
    val apiResultFlow: StateFlow<NetworkResult<ApiResponse<UserAuthResponseData>>?> = MutableStateFlow(null),

    //Events
    val onSignInClick: () -> Unit = {},
    val onSignInSuccessfully: (UserAuthResponseData?) -> Unit = {}
)