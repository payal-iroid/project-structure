package com.example.androidprojectstructure.ux.container.edit

import com.example.androidprojectstructure.model.domain.type.ProfileType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class EditProfileUiState(
    //data
    val editProfileTypeFlow: StateFlow<String> = MutableStateFlow(""),
    val profileIdFlow: StateFlow<Int> = MutableStateFlow(0),

    //event
    val onBackClick: () -> Unit = {}
)
