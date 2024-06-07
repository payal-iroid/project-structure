package com.example.androidprojectstructure.data.source.remote.repository

import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.repository.ApiRepository
import javax.inject.Inject


internal class ApiRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
) : ApiRepository, ApiCallHelper() {

    /** here lazyCall{} used for api calling place your api method inside it as shown below */

    /*
    override fun getSheetData(): Flow<NetworkResult<Common>> = lazyCall {
        apiService.getSheetsData()
    }
     */

    /*

    override fun getPlayerListWithFavorite(courtId: Int, apiCallback: ApiCallBackPlayerListWithFav<List<Int>>): Flow<PagingData<PlayerListWithFavorite>> = Pager(
        config = PagingConfig(pageSize = PER_PAGE, maxSize = CACHES_SIZE, enablePlaceholders = false),
        pagingSourceFactory = { PlayerListWithFavPagingSource(courtId, apiService, apiCallBack = apiCallback) }
    ).flow

    */


    /*
        override fun getChatHistory(matchId: Int): Flow<PagingData<Chat>> = Pager(
        config = PagingConfig(pageSize = PER_PAGE, maxSize = CACHES_SIZE),
        pagingSourceFactory = { ChatPagingSource(matchId = matchId, apiService = apiService) }
    ).flow

    */

}