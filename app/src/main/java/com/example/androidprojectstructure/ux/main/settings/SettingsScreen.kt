package com.example.androidprojectstructure.ux.main.settings

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.ui.compose.common.ScreenTitleText
import com.example.androidprojectstructure.ui.networkresult.NetworkResultHandler

@ExperimentalMaterial3Api
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    AppScaffold(
        topAppBar = {
            ScreenTitleText(
                titleText = "Settings",
                titleTextAlign = TextAlign.Center
            )
        },
        navBarData = null
    ) {
        val apiResultFlow by uiState.apiResultFlow.collectAsStateWithLifecycle()
        apiResultFlow?.let {
            NetworkResultHandler(networkResult = it, onSuccess = {
                uiState.onLogoutSuccessFully()
            })
        }
        SettingScreenContent(uiState = uiState)
    }
    HandleNavigation(viewModelNav = viewModel, navController = navController)
}

@Composable
private fun SettingScreenContent(uiState: SettingsUiState) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = {
            uiState.onLogoutClick()
        }) {
            //Container flow which contain sub screens of the app
            Text(
                text = "Logout",
                fontSize = 16.sp
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val uiState = SettingsUiState()
    Surface {
        SettingScreenContent(uiState = uiState)
    }
}