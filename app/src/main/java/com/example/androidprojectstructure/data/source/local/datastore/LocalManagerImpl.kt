package com.example.androidprojectstructure.data.source.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidprojectstructure.domain.manager.LocalManager
import com.example.androidprojectstructure.domain.model.UserData
import com.example.androidprojectstructure.utils.obj.Constants.DataStore.ACCESS_TOKEN
import com.example.androidprojectstructure.utils.obj.Constants.DataStore.PREFERENCE_NAME
import com.google.gson.Gson
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton


/* data store declaration */
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = PREFERENCE_NAME)

@Singleton
class LocalManagerImpl @Inject constructor(private val context: Context) : LocalManager {

    override suspend fun retrieveUserData(): UserData? {
        val jsonString = context.dataStore.data.firstOrNull()?.get(USER_DATA)
        /*   read from   */
        if (jsonString.isNullOrEmpty()) {
            return null
        }
        return Gson().fromJson(jsonString, UserData::class.java)
    }

    override suspend fun saveUserData(userData: UserData) {
        val jsonString = Gson().toJson(userData)
        context.dataStore.edit { preferences ->
            /*  write to */
            preferences[USER_DATA] = jsonString
        }
    }

    override suspend fun clearStorage() {
        /* clear all data */
        context.dataStore.edit { it.clear() }
    }

    override suspend fun clearUserData() {
        context.dataStore.edit { it.remove(USER_DATA) }
    }

    companion object {
        private val USER_DATA = stringPreferencesKey(ACCESS_TOKEN)
    }

}

