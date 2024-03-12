package com.example.androidprojectstructure.ux.main.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.ui.compose.common.ScreenTitleText

@ExperimentalMaterial3Api
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    AppScaffold(
        topAppBar = {
            ScreenTitleText(
                titleText = "Home",
                titleTextAlign = TextAlign.Center
            )
        },
        navBarData = null
    ) {
        HomeScreenContent(uiState = uiState)
    }
    HandleNavigation(viewModelNav = viewModel, navController = navController)
}

@Composable
private fun HomeScreenContent(uiState: HomeUiState) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = {
            uiState.onClickOContainerButton()
        }) {
            //Container flow which contain sub screens of the app
            Text(
                text = "Navigate to Container Flow",
                fontSize = 16.sp
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val uiState = HomeUiState()
    Surface {
        HomeScreenContent(uiState = uiState)
    }
}