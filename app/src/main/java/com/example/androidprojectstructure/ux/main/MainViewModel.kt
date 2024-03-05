package com.example.androidprojectstructure.ux.main

import androidx.lifecycle.ViewModel
import com.example.androidprojectstructure.navigation.DefaultNavBarConfig
import com.example.androidprojectstructure.navigation.ViewModelNav
import com.example.androidprojectstructure.navigation.ViewModelNavBar
import com.example.androidprojectstructure.navigation.ViewModelNavBarImpl
import com.example.androidprojectstructure.navigation.ViewModelNavImpl
import com.example.androidprojectstructure.ux.main.bottombar.NavBarItem
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel
@Inject constructor(): ViewModel(), ViewModelNavBar<NavBarItem> by ViewModelNavBarImpl(NavBarItem.HOME, DefaultNavBarConfig(NavBarItem.getNavBarItemRouteMap())) {}