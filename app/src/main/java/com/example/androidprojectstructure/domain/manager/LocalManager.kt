package com.example.androidprojectstructure.domain.manager

import com.example.androidprojectstructure.domain.model.UserData

interface LocalManager {

    suspend fun retrieveUserData(): UserData?

    suspend fun saveUserData(userData: UserData)

    suspend fun clearStorage()

    suspend fun clearUserData()

}