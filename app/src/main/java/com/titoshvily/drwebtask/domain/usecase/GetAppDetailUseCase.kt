package com.titoshvily.drwebtask.domain.usecase

import com.titoshvily.drwebtask.domain.model.AppDetail
import com.titoshvily.drwebtask.domain.repository.AppRepository

class GetAppDetailUseCase(
    private val repository: AppRepository
) {
    suspend operator fun invoke(packageName: String): AppDetail? {
        return repository.getAppDetail(packageName)
    }
}