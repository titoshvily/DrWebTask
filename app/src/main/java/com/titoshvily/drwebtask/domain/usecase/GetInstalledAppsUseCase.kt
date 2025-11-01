package com.titoshvily.drwebtask.domain.usecase

import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.domain.repository.AppRepository

class GetInstalledAppsUseCase(
    private val repository: AppRepository
) {
    suspend operator fun invoke(): List<AppInfo> {
        return repository.getInstalledApps()
    }
}