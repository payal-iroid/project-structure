package com.example.androidprojectstructure.data.source.remote.interceptor

import com.example.androidprojectstructure.ExampleApplication
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthorizationInterceptor @Inject constructor() : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val mainResponse = chain.proceed(chain.request())

        if (mainResponse.code == 401)
            ExampleApplication.instance?.unAuthorizedAction()
        else if (mainResponse.code == 403)
            ExampleApplication.instance?.restartApp()

        return mainResponse
    }

}