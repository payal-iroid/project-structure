package com.example.androidprojectstructure.ux.main.home

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class HomeUiState(
    //data
    val homeDataFlow: StateFlow<String> = MutableStateFlow(""),

    //event
    val onClickOContainerButton: () -> Unit = {}
)