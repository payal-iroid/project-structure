package com.example.androidprojectstructure.data.source.pagger

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.androidprojectstructure.data.source.remote.ApiService
import com.example.androidprojectstructure.domain.model.Chat
import com.example.androidprojectstructure.utils.obj.Constants.Network.NF
import com.example.androidprojectstructure.utils.obj.Constants.Network.PER_PAGE
import okio.IOException
import retrofit2.HttpException
import timber.log.Timber

class ChatPagingSource(
    private val matchId: Int,
    private val apiService: ApiService,
) : PagingSource<Int, Chat>() /** here put your respective model class in the place of Chat */
{

    companion object {
        private const val STARTING_KEY: Int = 1
        private const val PAGE_LIMIT = PER_PAGE
    }

    override fun getRefreshKey(state: PagingState<Int, Chat>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Chat> {
        return try {

            val pageNo = params.key ?: STARTING_KEY
            val prevKey = if (pageNo == STARTING_KEY) null else pageNo - 1

            val response = apiService.getChat(
                matchId = matchId,
                perPage = PAGE_LIMIT,
                page = pageNo
            )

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