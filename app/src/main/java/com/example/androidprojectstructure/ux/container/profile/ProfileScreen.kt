@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.androidprojectstructure.ux.container.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.model.domain.type.ProfileType
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.ui.compose.common.ScreenTitleText
import com.example.androidprojectstructure.ui.compose.common.TopBarWithTitleTextAndBack

@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    AppScaffold(
        topAppBar = {
            TopBarWithTitleTextAndBack(
                titleText = "Profile",
                titleTextAlign = TextAlign.Center,
                onBackClick = {
                    uiState.onBackClick()
                }
            )
        },
        navBarData = null
    ) {
        ProfileScreenContent(uiState)
    }
    HandleNavigation(viewModelNav = viewModel, navController = navController)
}

@Composable
private fun ProfileScreenContent(uiState: ProfileUiState) {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        SelectEditProfileType(uiState)
    }
}

@Composable
private fun SelectEditProfileType(uiState: ProfileUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "Select Profile Type For Edit",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Start
        )

        val profileItems = uiState.dropDownProfileType
        var expanded by remember { mutableStateOf(false) }
        val profileTypeFlow by uiState.profileTypeFlow.collectAsStateWithLifecycle()

        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
        ) {

            ExposedDropdownMenuBox(
                modifier = Modifier
                    .fillMaxWidth(),
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {
                val selectedText: String? = profileTypeFlow?.typeId?.let { stringResource(it) }
                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    value = selectedText.orEmpty(),
                    onValueChange = {},
                    placeholder = { Text(text = "Select profile type") },
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    colors = ExposedDropdownMenuDefaults.textFieldColors()
                )

                DropdownMenu(
                    modifier = Modifier
                        .exposedDropdownSize(),
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    profileItems.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(text = stringResource(item.dropDownProfileType.typeId)) },
                            onClick = {
                                uiState.onTypeSelected(item.dropDownProfileType)
                                expanded = false
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                        )
                    }
                }
            }
        }

        Button(
            onClick = {
                uiState.onEditProfileClick()
            },
            modifier = Modifier.padding(12.dp)
        ) {
            //Container flow which contain sub screens of the app
            Text(
                text = "Edit Profile",
                fontSize = 16.sp
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val uiState = ProfileUiState(
        dropDownProfileType = listOf(
            EditProfileTypeData(dropDownProfileType = ProfileType.FULL_PROFILE),
            EditProfileTypeData(dropDownProfileType = ProfileType.SOME_PART_OF_PROFILE)
        )
    )
    Surface {
        ProfileScreenContent(uiState = uiState)
    }
}