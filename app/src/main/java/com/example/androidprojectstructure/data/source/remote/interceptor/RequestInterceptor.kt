package com.example.androidprojectstructure.data.source.remote.interceptor

import com.example.androidprojectstructure.ExampleApplication
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber
import java.nio.charset.Charset


class RequestInterceptor : Interceptor {

    //temporary
    private val token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9.eyJhdWQiOiIyIiwianRpIjoiY2Q5MjdhYzhjYjBkMzAwZjk3MjNhY2RhYjBiZDViY2Y4MzI3ZTgzZDczN2Y0YTYzNGRjYWViZTczNzk2N2YwOTY1OWJjYjY2M2ZhNDM0MGEiLCJpYXQiOjE3MTU3NjM0ODQuNzE5MjY5LCJuYmYiOjE3MTU3NjM0ODQuNzE5Mjc0LCJleHAiOjE3NDcyOTk0ODQuNjk4OTQsInN1YiI6IjciLCJzY29wZXMiOlsiKiJdfQ.sN0OUPS-oqeuiU1LgD2CdVKhM_i6OktkDG-UVe1gXjsDsQovao0JRkS-41zEVEZE_It_gxQfQDDUWXu4x1Sjgb-jOKqoTVRU1uNnbXC62hMdLLKTQGzpnXxV3fMcnHkQqVSaD5547FR9mEhAHr2MilE0EfLmXq2Y-SxMF5EqRo7H1FYrpcC1rifI8gleK1gyQre9WlIGsx7p8qH3WPR3f3T1Ia28n3BZEdxmE-yOQ-E5jMra3PIEigu8AW6Q7OGQHPbJxBqd1ZfNNQU4mZNHjJEnUGW4y8mqIjjUNVZpOeNKVs_dzeF5DPpYtCcmW35toN_2qPemqzZhSKjZme5gQ5iNSeyCjPqLS9FBbkHjycJqZAC4VtmaI0UpAE6tKysdGqPGlahzBqzG4brt2vPSCr6V7ZVefIuRDNlZ7TvNLLuMJfgbta1MlHJBVPweiCXgBzZCx0Kgzj7egwcVXFUqcKsXZfXwyXSUaGbomZz-d0RE5WgMNZJpUWMN350ojxBGTkTy6nSBdrvy_rMc_sqyPPk_TCYvyqmr8QL5mkqkSo3jlbjMhyZJIGRIDtgViBuW3dIfIJtj5mgJx7sOmX-3qIswf181BCwAu0igBwUBsY1C5O30eVgrrbi9a8yPioSR7KVqtuGFMzkpz3JGwy9hu7PEfgMn6LdmcSTXKJd-xMo"

    //Use this below
    //private val token: String? get() = ExampleApplication.instance?.userData?.data?.auth?.accessToken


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
