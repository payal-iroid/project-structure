package com.example.androidprojectstructure.data.source.remote.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.androidprojectstructure.data.source.pagger.MatchListPagingSource
import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.model.MatchList
import com.example.androidprojectstructure.data.source.remote.ApiRepository
import com.example.androidprojectstructure.utils.obj.Constants
import com.example.androidprojectstructure.utils.obj.Constants.Network.CACHES_SIZE
import com.example.androidprojectstructure.utils.obj.Constants.Network.PER_PAGE
import kotlinx.coroutines.flow.Flow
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

    override fun getMatchList(type: Constants.Type): Flow<PagingData<MatchList>> = Pager(
        config = PagingConfig(pageSize = PER_PAGE, maxSize = CACHES_SIZE),
        pagingSourceFactory = { MatchListPagingSource(type = type.type, apiService) }
    ).flow

}