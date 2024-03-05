package com.example.androidprojectstructure.ux.startup.auth.signin

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@HiltViewModel
class SignInViewModel
@Inject constructor(
    @ApplicationContext context: Context,
    getSignInUiStateUseCase: GetSignInUiStateUseCase
) : ViewModel(), ViewModelNav by ViewModelNavImpl() {
    val uiState: SignInUiState = getSignInUiStateUseCase(context = context, coroutineScope = viewModelScope) { navigate(it) }
}