package com.example.androidprojectstructure.data.source.remote

import com.example.androidprojectstructure.data.dto.apiresponse.ApiResponse
import com.example.androidprojectstructure.domain.model.MatchList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    /**
    - for Simple request

    @GET(BottomSheetCommon.COMMON)
    suspend fun getSheetsData(): Response<Common>
     */

    @GET(EndPoints.Main.MATCH_LIST)
    suspend fun getMatchList(
        @Query("type") type: String,
        @Query("perPage") perPage: Int? = null,
        @Query("page") page: Int? = null
    ): Response<ApiResponse<MatchList>>

}