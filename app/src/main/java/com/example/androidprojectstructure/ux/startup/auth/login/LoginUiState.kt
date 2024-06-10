package com.example.androidprojectstructure.ux.startup.auth.login

data class LoginUiState(
    val email: String = "",
    val emailErrorMsg: String? = "",
    val password: String = "",
    val passwordErrorMsg: String? = null,
    /*--------------------------*/
    val isLoading: Boolean = false,
    val errorMsg: String? = null,
    val successMsg: String? = null,
    val navigateToMain: Boolean = false
)

sealed interface LoginUiEvent {
    data class Email(val email: String) : LoginUiEvent
    data class Password(val password: String) : LoginUiEvent
    object Login : LoginUiEvent
    object ToastShown : LoginUiEvent
}

const val USERNAME = "iroid"
const val PASSWORD = "test"