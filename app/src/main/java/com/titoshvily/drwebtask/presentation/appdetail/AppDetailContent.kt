package com.titoshvily.drwebtask.presentation.appdetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.titoshvily.drwebtask.domain.model.AppDetail
import com.titoshvily.drwebtask.domain.model.AppInfo
import com.titoshvily.drwebtask.presentation.common.AppIcon
import com.titoshvily.drwebtask.presentation.common.DetailItem

@Composable
fun AppDetailContent(appDetail: AppDetail, modifier: Modifier = Modifier) {
    val appInfo = appDetail.appInfo

    Column(modifier = modifier) {
        AppHeader(appInfo)
        AppDetailsCard(appDetail)
    }
}

@Composable
private fun AppHeader(appInfo: AppInfo) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppIcon(appInfo.icon, appInfo.name)
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = appInfo.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun AppDetailsCard(appDetail: AppDetail) {
    val appInfo = appDetail.appInfo

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            DetailItem(
                title = "Package Name",
                value = appInfo.packageName
            )
            DetailItem(
                title = "Version Name",
                value = appInfo.versionName ?: "Unknown"
            )
            DetailItem(
                title = "Version Code",
                value = appInfo.versionCode.toString()
            )
            DetailItem(
                title = "APK Checksum (SHA-256)",
                value = appDetail.checksum,
                isMonospace = true
            )
        }
    }
}