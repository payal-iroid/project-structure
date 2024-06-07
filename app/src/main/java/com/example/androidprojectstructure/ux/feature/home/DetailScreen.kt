package com.example.androidprojectstructure.ux.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.androidprojectstructure.ux.component.NavigateUpTopBarComponent

@Composable
fun DetailScreen(
    viewModel: DetailViewModel,
    navigateUp: () -> Unit
) {


    Scaffold(
        containerColor = Color.White,
        topBar = {
            NavigateUpTopBarComponent(
                title = "Detail Screen",
                isUpVisible = true,
                navigateUp = navigateUp
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text(text = viewModel.name)
        }
    }
}