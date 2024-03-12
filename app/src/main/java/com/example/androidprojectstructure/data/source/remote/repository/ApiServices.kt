package com.example.androidprojectstructure.data.source.remote.repository

import com.example.androidprojectstructure.data.source.remote.EndPoints
import com.example.androidprojectstructure.model.domain.request.signin.SignInRequest
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import kotlinx.coroutines.Deferred
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiServices {

    @POST(EndPoints.Auth.SIGN_IN)
     suspend fun doSignIn(
        @Body signInRequest: SignInRequest
    ): Response<ApiResponse<UserAuthResponseData>>

     @POST(EndPoints.Auth.LOG_OUT)
     suspend fun doLogOut(): Response<ApiResponse<Any>>
}