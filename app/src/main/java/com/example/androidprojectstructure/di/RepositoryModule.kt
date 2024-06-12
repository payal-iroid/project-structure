package com.example.androidprojectstructure.di


import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.data.source.remote.repository.ApiRepositoryImpl
import com.example.androidprojectstructure.data.source.remote.ApiRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule {

    @Singleton
    @Provides
    fun provideApiRepository(apiService: ApiService): ApiRepository {
        return ApiRepositoryImpl(apiService)
    }

}