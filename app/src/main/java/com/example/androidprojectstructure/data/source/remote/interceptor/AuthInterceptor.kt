package com.example.androidprojectstructure.data.source.remote.interceptor

import com.example.androidprojectstructure.App
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val mainResponse = chain.proceed(chain.request())
        if (mainResponse.code == 403) {
            App.instance?.restartApp()
        }
        return mainResponse
    }

}