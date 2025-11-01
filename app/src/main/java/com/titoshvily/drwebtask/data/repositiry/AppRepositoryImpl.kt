package com.titoshvily.drwebtask.data.repositiry

import android.content.Context
import android.os.Build
import com.titoshvily.drwebtask.data.util.ChecksumCalculator
import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.domain.model.AppDetail
import com.titoshvily.drwebtask.domain.repository.AppRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext



class AppRepositoryImpl(
    private val context: Context,
    private val checksumCalculator: ChecksumCalculator
) : AppRepository {

    override suspend fun getInstalledApps(): List<AppInfo> {
        return withContext(Dispatchers.IO) {
            val pm = context.packageManager
            val packages = pm.getInstalledPackages(0)

            packages.map { packageInfo ->
                val appInfo = packageInfo.applicationInfo
                AppInfo(
                    packageName = packageInfo.packageName,
                    name = appInfo?.loadLabel(pm).toString(),
                    versionName = packageInfo.versionName,
                    versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                        packageInfo.longVersionCode
                    } else {
                        packageInfo.versionCode.toLong()
                    },
                    icon = appInfo?.loadIcon(pm),
                    apkPath = appInfo?.sourceDir ?: ""
                )
            }.sortedBy { it.name.lowercase() }
        }
    }

    override suspend fun getAppDetail(packageName: String): AppDetail? {
        return withContext(Dispatchers.IO) {
            try {
                val apps = getInstalledApps()
                val appInfo = apps.find { it.packageName == packageName }
                appInfo?.let {
                    val checksum = calculateChecksum(it.apkPath)
                    AppDetail(it, checksum)
                }
            } catch (e: Exception) {
                null
            }
        }
    }

    override suspend fun calculateChecksum(apkPath: String): String {
        return checksumCalculator.calculate(apkPath)
    }
}