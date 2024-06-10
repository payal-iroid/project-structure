package com.example.androidprojectstructure.activity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidprojectstructure.ExampleApplication
import com.example.androidprojectstructure.navigation.Graph
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

class MainViewModel @Inject constructor() : ViewModel() {

    private var job: Job? = null

    var startDestination by mutableStateOf("")
        private set

    init {
        getDestination()
    }

    private fun getDestination() {
        job?.cancel()
        job = viewModelScope.launch {
            val token = /*ExampleApplication.instance?.token ?: ""*/ ""
            Timber.d("token: $token")
            startDestination = if (token.isEmpty()) Graph.AUTH else Graph.MAIN
//            startDestination = if (token.isEmpty()) Graph.MAIN else Graph.MAIN
        }
    }

    override fun onCleared() {
        super.onCleared()
        job?.cancel()
        job = null
    }

}



