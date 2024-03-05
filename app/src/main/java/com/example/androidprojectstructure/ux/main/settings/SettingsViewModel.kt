package com.example.androidprojectstructure.ux.main.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel
@Inject constructor(
    @ApplicationContext context: Context,
    getSettingsUiStateUseCase: GetSettingsUiStateUseCase
) : ViewModel(), ViewModelNav by ViewModelNavImpl() {
    val uiState: SettingsUiState = getSettingsUiStateUseCase(context = context, coroutineScope = viewModelScope) { navigate(it) }
}