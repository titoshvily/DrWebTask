package com.titoshvily.drwebtask.domain.repository

import com.titoshvily.drwebtask.domain.model.AppDetail
import com.titoshvily.drwebtask.domain.model.AppInfo

interface AppRepository {
    suspend fun getInstalledApps(): List<AppInfo>
    suspend fun getAppDetail(packageName: String): AppDetail?
    suspend fun calculateChecksum(apkPath: String): String
}