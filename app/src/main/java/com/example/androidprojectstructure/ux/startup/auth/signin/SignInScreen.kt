package com.example.androidprojectstructure.ux.startup.auth.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.navigation.HandleNavigation
import com.example.androidprojectstructure.navigation.scaffold.AppScaffold
import com.example.androidprojectstructure.ui.compose.common.ScreenTitleText
import com.example.androidprojectstructure.ui.networkresult.NetworkResultHandler


@ExperimentalMaterial3Api
@Composable
fun SignInScreen(
    navController: NavController,
    viewModel: SignInViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState
    AppScaffold(
        topAppBar = {
            ScreenTitleText(
                titleText = "User SignIn",
                titleTextAlign = TextAlign.Center
            )
        },
        scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
    ) {
        val apiResultFlow by uiState.apiResultFlow.collectAsStateWithLifecycle()
        apiResultFlow?.let {
            NetworkResultHandler(networkResult = it, onSuccess = { apiResponse ->
                uiState.onSignInSuccessfully(apiResponse.data)
            })
        }
        SignInScreenContent(uiState)
    }
    HandleNavigation(viewModelNav = viewModel, navController = navController)
}

@Composable
private fun SignInScreenContent(uiState: SignInUiState) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SingInInputFields(uiState)
    }
}

@Composable
private fun SingInInputFields(uiState: SignInUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        val email by uiState.emailFlow.collectAsStateWithLifecycle()
        val emailError by uiState.emailErrorFlow.collectAsStateWithLifecycle()
        val password by uiState.passwordFlow.collectAsStateWithLifecycle()
        val passwordError by uiState.passwordErrorFlow.collectAsStateWithLifecycle()

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = email,
            onValueChange = { uiState.onEmailValueChange(it) },
            label = { Text(text = "Email") },
            isError = !emailError.isNullOrEmpty(),
            supportingText = { emailError?.let { Text(text = it) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next, keyboardType = KeyboardType.Email),
            shape = OutlinedTextFieldDefaults.shape,
            colors = OutlinedTextFieldDefaults.colors()
        )

        var passwordVisible by rememberSaveable { mutableStateOf(false) }
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = password,
            onValueChange = { uiState.onPasswordValChange(it) },
            label = { Text(text = "Password") },
            isError = !passwordError.isNullOrEmpty(),
            supportingText = { passwordError?.let { Text(text = it) } },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Image(
                        painter = painterResource(
                            id = if (passwordVisible) R.drawable.pw_visible else R.drawable.pw_hide
                        ),
                        contentDescription = if (passwordVisible) stringResource(R.string.hide_password) else stringResource(R.string.show_password)
                    )
                }
            },
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done, keyboardType = KeyboardType.Password),
            shape = OutlinedTextFieldDefaults.shape,
            colors = OutlinedTextFieldDefaults.colors()
        )

        Button(
            onClick = { uiState.onSignInClick() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(text = "Sign In")
        }
    }
}


@Preview
@Composable
private fun Preview() {
    val uiState = SignInUiState()
    Surface {
        SignInScreenContent(uiState = uiState)
    }
}