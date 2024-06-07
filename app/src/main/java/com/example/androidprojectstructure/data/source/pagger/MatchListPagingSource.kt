package com.example.androidprojectstructure.data.source.pagger

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.model.MatchList
import com.example.androidprojectstructure.utils.obj.Constants
import com.example.androidprojectstructure.utils.obj.Constants.Network.NF
import com.example.androidprojectstructure.utils.obj.Constants.Network.PER_PAGE
import retrofit2.HttpException
import timber.log.Timber
import java.io.IOException


class MatchListPagingSource(
    private val type: String = Constants.Type.HOME.type,
    private val apiService: ApiService,
) : PagingSource<Int, MatchList>() {

    companion object {
        private const val STARTING_KEY = 1
        private const val PAGE_LIMIT = PER_PAGE
        private const val TAG = "MatchListPagingSource"
    }

    override fun getRefreshKey(state: PagingState<Int, MatchList>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MatchList> {
        return try {
            val pageNo = params.key ?: STARTING_KEY
            val prevKey = if (pageNo == STARTING_KEY) null else pageNo - 1

            val response = apiService.getMatchList(type = type, perPage = PAGE_LIMIT, page = pageNo)
            val nextKey = if (response.body()?.data.isNullOrEmpty()) null else pageNo + 1

            LoadResult.Page(
                data = response.body()?.data ?: emptyList(),
                prevKey = prevKey,
                nextKey = nextKey
            )

        } catch (e: IOException) {
            Timber.e(e)
            return LoadResult.Error(IOException(NF))
        } catch (e: HttpException) {
            Timber.e(e)
            return LoadResult.Error(e)
        } catch (exception: Exception) {
            Timber.e(exception)
            return LoadResult.Error(exception)
        }
    }
}

