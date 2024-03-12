package com.example.androidprojectstructure.ux.container.edit

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.ui.compose.common.TopBarWithTitleTextAndBack

@ExperimentalMaterial3Api
@Composable
fun EditProfileScreen(
    navController: NavController,
    viewModel: EditProfileViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    AppScaffold(
        topAppBar = {
            TopBarWithTitleTextAndBack(
                titleText = "Edit Profile",
                titleTextAlign = TextAlign.Center,
                onBackClick = {
                    uiState.onBackClick()
                }
            )
        },
        navBarData = null
    ) {
        EditProfileScreenContent(uiState)
    }
    HandleNavigation(viewModelNav = viewModel, navController = navController)
}

@Composable
private fun EditProfileScreenContent(uiState: EditProfileUiState) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            val profileType by uiState.editProfileTypeFlow.collectAsStateWithLifecycle()
            val profileID by uiState.profileIdFlow.collectAsStateWithLifecycle()

            Text(text = "Profile Type: $profileType", style = MaterialTheme.typography.titleMedium)
            Text(text = "Profile ID: $profileID", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val uiState = EditProfileUiState()
    Surface {
        EditProfileScreenContent(uiState = uiState)
    }
}