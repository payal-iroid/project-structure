package com.example.androidprojectstructure.ux.container.profile

import com.example.androidprojectstructure.model.domain.type.ProfileType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class ProfileUiState(
    //data
    val profileFlow: StateFlow<String> = MutableStateFlow(""),
    val dropDownProfileType: List<EditProfileTypeData> = emptyList(),
    val profileTypeFlow: StateFlow<ProfileType?> = MutableStateFlow(null),

    //event
    val onTypeSelected: (ProfileType) -> Unit = {},
    val onBackClick: () -> Unit = {},
    val onEditProfileClick: () -> Unit = {}
)