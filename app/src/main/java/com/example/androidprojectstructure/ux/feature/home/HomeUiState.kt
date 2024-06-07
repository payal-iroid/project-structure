package com.example.androidprojectstructure.ux.feature.home

data class HomeUiState(
    val isLoading: Boolean = false,
    val successMsg: String? = null,
    val errorMsg: String? = null
)

