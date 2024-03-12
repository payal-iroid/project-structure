package com.example.androidprojectstructure.data.source.remote.repository

import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.model.domain.request.signin.SignInRequest
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import kotlinx.coroutines.flow.Flow

interface ApiRepository {
    fun doLogin(signInRequest: SignInRequest): Flow<NetworkResult<ApiResponse<UserAuthResponseData>>>

    fun doLogout(): Flow<NetworkResult<ApiResponse<Any>>>
}