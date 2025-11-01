package com.titoshvily.drwebtask.presentation.appdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.titoshvily.drwebtask.domain.model.AppDetail
import com.titoshvily.drwebtask.domain.usecase.GetAppDetailUseCase
import com.titoshvily.drwebtask.presentation.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AppDetailViewModel(
    private val getAppDetailUseCase: GetAppDetailUseCase
) : ViewModel() {

    private val _detailState = MutableStateFlow<UiState<AppDetail>>(UiState.Loading)
    val detailState: StateFlow<UiState<AppDetail>> = _detailState

    fun loadAppDetail(packageName: String) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                val detail = getAppDetailUseCase(packageName)
                if (detail != null) {
                    _detailState.value = UiState.Success(detail)
                } else {
                    _detailState.value = UiState.Error("App not found")
                }
            } catch (e: Exception) {
                _detailState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}