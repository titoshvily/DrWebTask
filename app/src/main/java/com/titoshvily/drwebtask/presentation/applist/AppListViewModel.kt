package com.titoshvily.drwebtask.presentation.applist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.domain.usecase.GetInstalledAppsUseCase
import com.titoshvily.drwebtask.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppListViewModel(
    private val getInstalledAppsUseCase: GetInstalledAppsUseCase
) : ViewModel() {

    private val _appsState = MutableStateFlow<UiState<List<AppInfo>>>(UiState.Loading)
    val appsState: StateFlow<UiState<List<AppInfo>>> = _appsState

    init {
        loadApps()
    }

    fun loadApps() {
        viewModelScope.launch {
            _appsState.value = UiState.Loading
            try {
                val apps = getInstalledAppsUseCase()
                _appsState.value = UiState.Success(apps)
            } catch (e: Exception) {
                _appsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun refresh() {
        loadApps()
    }
}