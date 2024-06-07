package com.example.androidprojectstructure.ux.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.androidprojectstructure.domain.model.MatchList
import com.example.androidprojectstructure.ux.component.NavigateUpTopBarComponent

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    parentPadding: PaddingValues,
    navigateToDetailScreen: (String) -> Unit,
) {

    val matchList = viewModel.getPastMatchList.collectAsLazyPagingItems()

    Scaffold(
        containerColor = White,
        topBar = {
            NavigateUpTopBarComponent(title = "Home Screen", isUpVisible = false)
        }
    ) { paddingValues ->

        HomeScreenContent(
            modifier = Modifier.padding(top = paddingValues.calculateTopPadding(), bottom = parentPadding.calculateBottomPadding()),
            matchList = matchList,
            navigateToDetailScreen = navigateToDetailScreen
        )
    }
}


@Composable
private fun HomeScreenContent(
    modifier: Modifier = Modifier,
    matchList: LazyPagingItems<MatchList>,
    navigateToDetailScreen: (String) -> Unit,
) {

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        matchList.loadState.refresh.apply {

            when (this) {

                is LoadState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "Something went wrong!\n Retry", modifier = Modifier.clickable(onClick = { matchList.retry() }))
                    }
                }

                is LoadState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "Loading...")
                    }
                }

                is LoadState.NotLoading -> {

                    LazyColumn(
                        contentPadding = PaddingValues(18.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp),
                        modifier = Modifier
                            .weight(1f)
                    ) {

                        items(
                            matchList.itemCount,
                            key = matchList.itemKey { player -> player.id }
                        ) { index ->

                            matchList[index]?.let { item ->
                                HomeCourtPlayerListItem(
                                    text = item.homeCourt + index,
                                    onClick = {
                                        navigateToDetailScreen(item.homeCourt)
                                    }
                                )
                            }
                        }

                        when (matchList.loadState.append) {
                            is LoadState.Error -> {
                                item {
                                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                        Text(text = "Something went wrong!\n Retry", modifier = Modifier.clickable(onClick = { matchList.retry() }))
                                    }
                                }
                            }

                            LoadState.Loading -> {
                                item {
                                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                        Text(text = "Loading")
                                    }
                                }
                            }

                            is LoadState.NotLoading -> Unit
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun HomeCourtPlayerListItem(
    text: String,
    onClick: () -> Unit
) {
    Box(modifier = Modifier.heightIn(min = 48.dp)) {
        Text(
            text = text, modifier = Modifier
                .clickable(onClick = onClick)
                .fillMaxWidth()
        )
    }
}
