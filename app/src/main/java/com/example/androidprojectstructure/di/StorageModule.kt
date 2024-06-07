package com.example.androidprojectstructure.di

import android.content.Context
import com.example.androidprojectstructure.data.source.local.datastore.LocalManagerImpl
import com.example.androidprojectstructure.domain.manager.LocalManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class StorageModule {

    @Provides
    @Singleton
    fun provideLocalStorage(@ApplicationContext context: Context): LocalManager {
        return LocalManagerImpl(context)
    }

}