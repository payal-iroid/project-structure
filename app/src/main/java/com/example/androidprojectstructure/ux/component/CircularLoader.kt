package com.app.uistatemanagementdemo.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import com.example.androidprojectstructure.ui.theme.primaryGreen

@Composable
fun CircularLoader(
    modifier: Modifier = Modifier.fillMaxSize(),
    color: Color = primaryGreen,
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator(trackColor = Color.Transparent, strokeCap = StrokeCap.Round, color = color)
    }

}