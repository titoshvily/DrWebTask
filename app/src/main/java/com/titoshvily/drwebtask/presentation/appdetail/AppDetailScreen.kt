package com.titoshvily.drwebtask.presentation.appdetail

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.titoshvily.drwebtask.presentation.common.ErrorScreen
import com.titoshvily.drwebtask.presentation.common.LoadingScreen
import com.titoshvily.drwebtask.presentation.common.OpenAppButton
import com.titoshvily.drwebtask.presentation.common.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDetailScreen(
    viewModel: AppDetailViewModel,
    packageName: String,
    onBackClick: () -> Unit
) {
    val detailState by viewModel.detailState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("App Details") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            when (val state = detailState) {
                is UiState.Success -> {
                    OpenAppButton(state.data.appInfo.packageName)
                }
                else -> {}
            }
        }
    ) { padding ->
        when (val state = detailState) {
            is UiState.Loading -> LoadingScreen()
            is UiState.Success -> AppDetailContent(
                appDetail = state.data,
                modifier = Modifier.padding(padding)
            )
            is UiState.Error -> ErrorScreen(
                message = state.message,
                onRetry = { viewModel.loadAppDetail(packageName) }
            )
        }
    }
}