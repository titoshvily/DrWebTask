package com.titoshvily.drwebtask.presentation.applist

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.presentation.common.ErrorScreen
import com.titoshvily.drwebtask.presentation.common.LoadingScreen
import com.titoshvily.drwebtask.presentation.common.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppListScreen(
    viewModel: AppListViewModel,
    onAppClick: (String) -> Unit
) {
    val appsState by viewModel.appsState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Installed Apps") })
        }
    ) { padding ->
        when (val state = appsState) {
            is UiState.Loading -> LoadingScreen()
            is UiState.Success -> AppListContent(
                apps = state.data,
                onAppClick = onAppClick,
                modifier = Modifier.padding(padding)
            )
            is UiState.Error -> ErrorScreen(
                message = state.message,
                onRetry = { viewModel.refresh() }
            )
        }
    }
}

@Composable
fun AppListContent(
    apps: List<AppInfo>,
    onAppClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(apps) { app ->
            AppListItem(
                app = app,
                onClick = { onAppClick(app.packageName) }
            )
        }
    }
}