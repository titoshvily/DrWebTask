package com.titoshvily.drwebtask.domain.model

import android.graphics.drawable.Drawable

data class AppInfo(
    val packageName: String,
    val name: String,
    val versionName: String?,
    val versionCode: Long,
    val icon: Drawable?,
    val apkPath: String
)
