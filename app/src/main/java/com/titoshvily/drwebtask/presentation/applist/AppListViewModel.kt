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

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private var allApps = emptyList<AppInfo>()

    init {
        loadApps()
    }

    fun loadApps() {
        viewModelScope.launch {
            _appsState.value = UiState.Loading
            try {
                allApps = getInstalledAppsUseCase()
                applySearch()
            } catch (e: Exception) {
                _appsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        applySearch()
    }

    private fun applySearch() {
        val query = _searchQuery.value.trim()

        val filteredApps = if (query.isEmpty()) {
            allApps
        } else {
            allApps.filter { app ->

                app.name.startsWith(query, ignoreCase = true) ||
                        // Или по первым буквам пакета
                        app.packageName.startsWith(query, ignoreCase = true) ||

                        app.name.split(" ").any { word ->
                            word.startsWith(query, ignoreCase = true)
                        }
            }.sortedWith(
                compareBy<AppInfo> { app ->

                    when {
                        app.name.startsWith(query, ignoreCase = true) -> 0
                        app.packageName.startsWith(query, ignoreCase = true) -> 1
                        else -> 2
                    }
                }.thenBy { it.name }
            )
        }

        _appsState.value = UiState.Success(filteredApps)
    }

    fun refresh() {
        loadApps()
    }
}