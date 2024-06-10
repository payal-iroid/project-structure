package com.example.androidprojectstructure.ux.startup.auth.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.usecase.ValidationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class LoginViewModel @Inject constructor(
    private val apiService: ApiService,
    private val validationUseCase: ValidationUseCase
) : ViewModel() {

    /**
     * In this viewModel we are pretending that we are doing network call and
     * managing states for ui.
     * */

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun event(event: LoginUiEvent) {
        when (event) {

            is LoginUiEvent.Email -> {
                /**we are changing data and validating credential in runtime*/
                _uiState.update { state ->
                    state.copy(
                        email = event.email,
                        emailErrorMsg = validationUseCase.blankStringValidator(value = event.email, message = "email require*").errorMsg,
                        errorMsg = null
                    )
                }
            }

            is LoginUiEvent.Password -> {
                _uiState.update { state ->
                    state.copy(
                        password = event.password,
                        passwordErrorMsg = validationUseCase.blankStringValidator(value = event.password, message = "password require*").errorMsg,
                        errorMsg = null
                    )
                }
            }

            LoginUiEvent.ToastShown -> {
                _uiState.update { state ->
                    state.copy(successMsg = null, navigateToMain = true)
                }
            }

            LoginUiEvent.Login -> {
                login(_uiState.value)
            }

        }
    }

    private fun login(state: LoginUiState) {
        state.apply {

            val hasError = listOf(emailErrorMsg, passwordErrorMsg).any {
                /**this checking is there is any error or not in both fields*/
                it != null
            }

            if (hasError) {
                return
            }

            viewModelScope.launch {
                /**here this code demonstrating api call with delay of 3 sec*/
                _uiState.update { state ->
                    state.copy(isLoading = true)
                }
                delay(3000)
                matchCredential(email, password)
            }

        }

    }

    private fun matchCredential(email: String, password: String) {
        _uiState.value = if (email == USERNAME && password == PASSWORD) {
            LoginUiState(successMsg = "Login Successfully!")
        } else {
            LoginUiState(errorMsg = "Username or Password is incorrect.")
        }
    }

}


