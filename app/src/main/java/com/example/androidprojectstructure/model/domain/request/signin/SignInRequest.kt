package com.example.androidprojectstructure.model.domain.request.signin

import com.google.gson.annotations.SerializedName

data class SignInRequest(
    @SerializedName("email") var email: String = "",
    @SerializedName("password") var password: String = "",
    @SerializedName("roles") var roles: Int = 0
)