package com.example.androidprojectstructure.ux.startup.onboarding.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.navigation.HandleNavigation

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val uiStats = viewModel.splashUiState
    SplashScreenContent(uiStats)
    HandleNavigation(viewModelNav = viewModel, navController = navController)

}

@Composable
private fun SplashScreenContent(uiStats: SplashUiState) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier.size(300.dp),
            painter = painterResource(R.drawable.ic_android_logo),
            contentDescription = ""
        )
    }
}

@Preview
@Composable
private fun Preview() {
    val uiStats = SplashUiState()
    Surface {
        SplashScreenContent(uiStats = uiStats)
    }
}