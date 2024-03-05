package com.example.androidprojectstructure.ux.main.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@HiltViewModel
class HomeViewModel
@Inject constructor(
    @ApplicationContext context: Context,
    getHomeUiStateUseCase: GetHomeUiStateUseCase
) : ViewModel(), ViewModelNav by ViewModelNavImpl() {
    val uiState: HomeUiState = getHomeUiStateUseCase(context = context, coroutineScope = viewModelScope) { navigate(it) }
}