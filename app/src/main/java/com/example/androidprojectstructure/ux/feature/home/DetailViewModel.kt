package com.example.androidprojectstructure.ux.feature.home

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.androidprojectstructure.navigation.MainScreen
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val name = checkNotNull(savedStateHandle.get<String>(MainScreen.Home.DetailScreen.args))


}