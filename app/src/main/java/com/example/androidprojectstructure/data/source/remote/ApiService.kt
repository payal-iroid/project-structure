package com.example.androidprojectstructure.data.source.remote

import com.example.androidprojectstructure.data.dto.apiresponse.ApiResponse
import com.example.androidprojectstructure.domain.model.Chat
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    /**
    - for Simple request

    @GET(BottomSheetCommon.COMMON)
    suspend fun getSheetsData(): Response<Common>
     */


    /** - for paging request */
    @GET(EndPoints.Main.GROUP_CHAT)
    suspend fun getChat(
        @Query("match_id") matchId: Int,
        @Query("page") page: Int,
        @Query("limit") perPage: Int
    ): Response<ApiResponse<Chat>>

}