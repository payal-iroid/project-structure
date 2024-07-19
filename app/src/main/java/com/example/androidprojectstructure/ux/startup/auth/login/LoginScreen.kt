package com.example.androidprojectstructure.ux.startup.auth.login

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.uistatemanagementdemo.ui.ExampleButtonComponent
import com.example.androidprojectstructure.ux.startup.auth.component.OutlineTextFieldComponent

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    navigateToMain: () -> Unit
) {

    val ctx = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold {

        /*I have used scaffold just for demonstration purpose*/

        LoginScreenContent(
            uiState = uiState,
            event = viewModel::event,
            modifier = Modifier.padding(it)
        )

    }

    when {
        !uiState.successMsg.isNullOrBlank() -> {
            Toast.makeText(ctx, uiState.successMsg, Toast.LENGTH_SHORT).show()
            /*Here I have shown success message in Toast and then notified in ViewModel to set null value to successMsg*/
            viewModel.event(LoginUiEvent.ToastShown)
        }

        uiState.navigateToMain -> {
            navigateToMain()
        }

        /*....Other Cases*/
    }
}


@Preview
@Composable
private fun LoginScreenPrev() {
    LoginScreenContent(
        uiState = LoginUiState(),
        event = {},
    )
}


@Composable
private fun LoginScreenContent(
    uiState: LoginUiState,
    event: (LoginUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "USERNAME = iroid,  PASSWORD = test", modifier = Modifier.align(Alignment.TopStart))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(18.dp)
        ) {

            OutlineTextFieldComponent(
                value = uiState.email,
                errorMessage = uiState.emailErrorMsg,
                onValueChange = {
                    event(LoginUiEvent.Email(it))
                },
                header = "Username"
            )

            OutlineTextFieldComponent(
                value = uiState.password,
                errorMessage = uiState.passwordErrorMsg,
                onValueChange = {
                    event(LoginUiEvent.Password(it))
                },
                header = "Password"
            )

            uiState.errorMsg?.let {
                Text(
                    text = it,
                    fontSize = 12.sp,
                    color = Color.Red,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 18.dp),
                )
            }

            Spacer(modifier = Modifier.padding(18.dp))

            ExampleButtonComponent(text = "Login", isLoading = uiState.isLoading) {
                event(LoginUiEvent.Login)
            }

        }
    }

}






