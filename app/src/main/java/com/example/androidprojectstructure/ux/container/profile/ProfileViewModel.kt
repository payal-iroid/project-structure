package com.example.androidprojectstructure.ux.container.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel
@Inject constructor(
    getProfileUiStateUseCase: GetProfileUiStateUseCase
) : ViewModel(), ViewModelNav by ViewModelNavImpl() {
    val uiState: ProfileUiState = getProfileUiStateUseCase(coroutineScope = viewModelScope) { navigate(it) }
}