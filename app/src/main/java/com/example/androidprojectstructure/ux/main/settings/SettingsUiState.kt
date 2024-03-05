package com.example.androidprojectstructure.ux.main.settings

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class SettingsUiState(
    //data
    val settingsFlow: StateFlow<String> = MutableStateFlow(""),

    //events
    val onLogoutClick: () -> Unit = {}
)