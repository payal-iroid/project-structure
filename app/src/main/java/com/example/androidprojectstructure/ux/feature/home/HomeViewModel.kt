package com.example.androidprojectstructure.ux.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.androidprojectstructure.domain.model.MatchList
import com.example.androidprojectstructure.data.source.remote.ApiRepository
import com.example.androidprojectstructure.utils.connection.NetworkMonitor
import com.example.androidprojectstructure.utils.obj.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    networkMonitor: NetworkMonitor,
    repository: ApiRepository,
) : ViewModel() {

    private var job: Job? = null

    /* you can use this in screen to get network online|offline status */
    val isOffline = networkMonitor.isOnline.map(Boolean::not).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = false,
    )


    val getPastMatchList: Flow<PagingData<MatchList>> =
        repository.getMatchList(type = Constants.Type.GAME_PAST)
            .cachedIn(viewModelScope)


    override fun onCleared() {
        super.onCleared()
        job?.cancel()
        job = null
    }

    fun viewModelScope(content: () -> Unit) {
        job?.cancel()
        job = viewModelScope.launch { content() }
    }

}