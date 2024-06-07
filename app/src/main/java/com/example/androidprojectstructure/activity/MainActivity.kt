package com.example.androidprojectstructure.activity

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.androidprojectstructure.ExampleApp
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.utils.obj.AppUtils.setSplashAnimation
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            navigationBarStyle = SystemBarStyle.light(
                scrim = Color.TRANSPARENT,
                darkScrim = getColor(R.color.white)
            )
        )
        super.onCreate(savedInstanceState)
        installSplashScreen()
        setSplashAnimation()
        setContent {
            ExampleApp(startDestination = viewModel.startDestination)
        }
    }
}

