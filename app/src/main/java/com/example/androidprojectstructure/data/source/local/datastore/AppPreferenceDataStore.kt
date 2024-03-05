package com.example.androidprojectstructure.data.source.local.datastore

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidprojectstructure.data.source.Constants
import com.example.androidprojectstructure.model.domain.response.signin.Auth
import com.example.androidprojectstructure.model.domain.response.signin.UserAuthResponseData
import com.google.gson.Gson
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppPreferenceDataStore
@Inject constructor(
    private val application: Application
) {
    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
        name = "",
        corruptionHandler = ReplaceFileCorruptionHandler {
            emptyPreferences()
        }
    )

    //User Data
    suspend fun saveUserData(userAuthResponseData: UserAuthResponseData) {
        val userData = Gson().toJson(userAuthResponseData, UserAuthResponseData::class.java)
        application.dataStore.edit { pref ->
            pref[Keys.USER_DATA] = userData
        }
    }

    suspend fun getUserData(): UserAuthResponseData? {
        val userData = application.dataStore.data.firstOrNull()?.get(Keys.USER_DATA)
        if (userData.isNullOrEmpty()) {
            return null
        }

        return Gson().fromJson(userData, UserAuthResponseData::class.java)
    }


    //User auth data
    suspend fun saveUserAuthData(authData: Auth) {
        val userAuthData = Gson().toJson(authData, Auth::class.java)
        application.dataStore.edit { pref ->
            pref[Keys.USER_AUTH_DATA] = userAuthData
        }
    }

    suspend fun getUserAuthData(): Auth? {
        val userAuthData = application.dataStore.data.firstOrNull()?.get(Keys.USER_AUTH_DATA)
        if (userAuthData.isNullOrEmpty()) {
            return null
        }

        return Gson().fromJson(userAuthData, Auth::class.java)
    }

    //token time
    suspend fun saveAccessTokenStoreTime(storeTime: Long) {
        application.dataStore.edit { pref ->
            pref[Keys.ACCESS_TOKEN_SAVED_TIME] = storeTime
        }
    }

    suspend fun getAccessTokenStoreTime(): Long? {
        return application.dataStore.data.firstOrNull()?.get(Keys.ACCESS_TOKEN_SAVED_TIME)
    }

    //startUp flow start destination
    suspend fun saveStartUpStartDestination(screen: String?) {
        application.dataStore.edit { pref ->
            pref[Keys.START_DESTINATION] = screen ?: Constants.AppScreen.START_UP
        }
    }

    suspend fun getStatUpStartDestination(): String? {
        return application.dataStore.data.firstOrNull()?.get(Keys.START_DESTINATION)
    }


    //clearing whole pref data
    suspend fun clearAll() {
        application.dataStore.edit { it.clear() }
    }

    object Keys {
        val USER_DATA = stringPreferencesKey("userData")
        val USER_AUTH_DATA = stringPreferencesKey("userAuthData")
        val ACCESS_TOKEN_SAVED_TIME = longPreferencesKey("accessTokenSavedTime")
        val START_DESTINATION = stringPreferencesKey("startDestination")
    }

}