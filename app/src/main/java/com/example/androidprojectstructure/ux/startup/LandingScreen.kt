package com.example.androidprojectstructure.ux.startup

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color

@Composable
fun LandingScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Splash Screen", color = Color.Black, modifier = Modifier
                .align(Alignment.Center)
                .drawBehind {
                    drawCircle(
                        color = Color.Yellow,
                        radius = 300f
                    )
                }
        )
    }
}
