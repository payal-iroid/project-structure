package com.example.androidprojectstructure.data.source.remote.interceptor

import com.example.androidprojectstructure.ExampleApplication
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber
import java.nio.charset.Charset


class RequestInterceptor : Interceptor {

    private val token: String? get() = ExampleApplication.instance?.userData?.data?.auth?.accessToken

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val builder = request.newBuilder()
        builder.addHeader("Content-Type", "application/json")
        builder.addHeader("Accept", "application/json")

        if (!token.isNullOrBlank())
            builder.addHeader("Authorization", "Bearer $token")

        val response = chain.proceed(builder.build())

        //Use for log response
        val respString = getResponseString(response)
        Timber.i("intercept: $respString")

        return response
    }

    private fun getResponseString(response: Response): String? {
        val responseBody = response.body
        val source = responseBody?.source()
        source?.request(Long.MAX_VALUE) // Buffer the entire body.
        val buffer = source?.buffer
        var charset: Charset? = Charset.forName("UTF-8")
        val contentType = responseBody?.contentType()
        if (contentType != null) {
            charset = contentType.charset(Charset.forName("UTF-8"))
        }
        if (charset == null) {
            return ""
        }
        return buffer?.clone()?.readString(charset)
    }


}
