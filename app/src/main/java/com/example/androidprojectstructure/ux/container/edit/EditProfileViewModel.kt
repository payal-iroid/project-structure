package com.example.androidprojectstructure.ux.container.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.model.domain.type.ProfileType
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import com.example.androidprojectstructure.utils.ext.requireDateProfileType
import com.example.androidprojectstructure.utils.ext.requireInt
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class EditProfileViewModel
@Inject constructor(
    getEditProfileUiStateUseCase: GetEditProfileUiStateUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel(), ViewModelNav by ViewModelNavImpl() {
    private val profileType: ProfileType = savedStateHandle.requireDateProfileType(EditProfileRoute.Arg.PROFILE_TYPE)
    private val profileId: Int = savedStateHandle.requireInt(EditProfileRoute.Arg.PROFILE_ID)
    val uiState: EditProfileUiState = getEditProfileUiStateUseCase(profileType = profileType, profileId = profileId, coroutineScope = viewModelScope) { navigate(it) }
}