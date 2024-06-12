package com.example.androidprojectstructure.data.source.remote

import androidx.paging.PagingData
import com.example.androidprojectstructure.domain.model.MatchList
import com.example.androidprojectstructure.utils.obj.Constants
import kotlinx.coroutines.flow.Flow

/** this is global api repository used for networking. all method related to network define into this */
interface ApiRepository {

    /** paging calls */
    fun getMatchList(type: Constants.Type): Flow<PagingData<MatchList>>

}