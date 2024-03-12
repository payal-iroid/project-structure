package com.example.androidprojectstructure.data.source.remote.repository

import com.example.androidprojectstructure.data.source.remote.helper.NetworkResult
import com.example.androidprojectstructure.model.domain.request.signin.SignInRequest
import com.example.androidprojectstructure.model.domain.response.ApiResponse
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import com.example.androidprojectstructure.utils.ext.extractError
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject


class ApiRepositoryImpl @Inject constructor(
    private val apiServices: ApiServices
) : ApiRepository {
    override fun doLogin(signInRequest: SignInRequest): Flow<NetworkResult<ApiResponse<UserAuthResponseData>>> = flow {
        try {
            val response = apiServices.doSignIn(signInRequest)

            if (response.isSuccessful && response.body() != null) {
                emit(NetworkResult.Success(response.body()!!))
            } else {
                emit(NetworkResult.Error(response.errorBody().extractError()))
            }

        } catch (e: IOException) {
            // IOException for network failures.
            emit(NetworkResult.Error(e.message))
        } catch (e: HttpException) {
            // HttpException for any non-2xx HTTP status codes.
            if (e.code() == 401) {
                emit(NetworkResult.UnAuthenticated(e.message))
            } else {
                emit(NetworkResult.Error(e.message))
            }
        }
    }.onStart { emit(NetworkResult.Loading()) }.flowOn(Dispatchers.IO).catch { cause ->
        emit(NetworkResult.Error(cause.message))
    }

    override fun doLogout(): Flow<NetworkResult<ApiResponse<Any>>> = flow {
        try {
            val response = apiServices.doLogOut()

            if (response.isSuccessful && response.body() != null) {
                emit(NetworkResult.Success(response.body()!!))
            } else {
                emit(NetworkResult.Error(response.errorBody().extractError()))
            }

        } catch (e: IOException) {
            // IOException for network failures.
            emit(NetworkResult.Error(e.message))
        } catch (e: HttpException) {
            // HttpException for any non-2xx HTTP status codes.
            if (e.code() == 401) {
                emit(NetworkResult.UnAuthenticated(e.message))
            } else {
                emit(NetworkResult.Error(e.message))
            }
        }
    }.onStart { emit(NetworkResult.Loading()) }.flowOn(Dispatchers.IO).catch { cause ->
        emit(NetworkResult.Error(cause.message))
    }
}