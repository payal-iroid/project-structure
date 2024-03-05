package com.example.androidprojectstructure.ux.container

import androidx.lifecycle.ViewModel
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ContainerViewModel
@Inject constructor(): ViewModel(), ViewModelNav by ViewModelNavImpl(){
}