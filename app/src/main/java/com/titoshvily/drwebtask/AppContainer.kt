package com.titoshvily.drwebtask

import android.content.Context
import com.titoshvily.drwebtask.data.repositiry.AppRepositoryImpl

import com.titoshvily.drwebtask.data.util.SHA256ChecksumCalculator
import com.titoshvily.drwebtask.domain.repository.AppRepository
import com.titoshvily.drwebtask.domain.usecase.GetAppDetailUseCase
import com.titoshvily.drwebtask.domain.usecase.GetInstalledAppsUseCase
import com.titoshvily.drwebtask.presentation.appdetail.AppDetailViewModel
import com.titoshvily.drwebtask.presentation.applist.AppListViewModel

class AppContainer(private val context: Context) {
    private val checksumCalculator by lazy { SHA256ChecksumCalculator() }
    private val appRepository: AppRepository by lazy {
        AppRepositoryImpl(context, checksumCalculator)
    }

    private val getInstalledAppsUseCase: GetInstalledAppsUseCase by lazy {
        GetInstalledAppsUseCase(appRepository)
    }

    private val getAppDetailUseCase: GetAppDetailUseCase by lazy {
        GetAppDetailUseCase(appRepository)
    }

    fun provideAppListViewModel(): AppListViewModel {
        return AppListViewModel(getInstalledAppsUseCase)
    }

    fun provideAppDetailViewModel(): AppDetailViewModel {
        return AppDetailViewModel(getAppDetailUseCase)
    }
}