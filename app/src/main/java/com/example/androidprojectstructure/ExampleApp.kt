package com.example.androidprojectstructure

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.androidprojectstructure.navigation.ExampleNavHost
import com.example.androidprojectstructure.ui.theme.AndroidProjectStructureTheme

@Composable
fun ExampleApp(
    startDestination: String,
    modifier: Modifier = Modifier
) {
    AndroidProjectStructureTheme {
        Surface(
            modifier = modifier
                .fillMaxSize(),
            color = Color.White,
        ) {
            ExampleNavHost(startDestination = startDestination)
        }
    }
}

