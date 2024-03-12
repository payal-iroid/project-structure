package com.example.androidprojectstructure.ux.main.settings

import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SettingsUiState(
    //data
    val settingsFlow: StateFlow<String> = MutableStateFlow(""),
    val apiResultFlow: StateFlow<NetworkResult<ApiResponse<Any>>?> = MutableStateFlow(null),

    //events
    val onLogoutClick: () -> Unit = {},
    val onLogoutSuccessFully: () -> Unit = {}
)