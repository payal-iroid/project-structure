package com.example.androidprojectstructure.data.source.remote

import com.example.androidprojectstructure.BuildConfig

object EndPoints {
    object URLs {
        const val BASE_URL: String = BuildConfig.BASE_URL
    }

    object Auth {
        const val SIGN_IN: String = "login"
        const val LOG_OUT: String = "logout"
    }
}