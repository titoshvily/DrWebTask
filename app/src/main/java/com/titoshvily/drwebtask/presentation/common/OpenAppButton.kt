package com.titoshvily.drwebtask.presentation.common

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun OpenAppButton(packageName: String) {
    val context = LocalContext.current

    ExtendedFloatingActionButton(
        onClick = {
            openApp(context, packageName)
        },
        icon = {
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = "Open App"
            )
        },
        text = { Text("Open App") },
        modifier = Modifier.height(56.dp)
    )
}

private fun openApp(context: Context, packageName: String) {
    try {
        val intent = context.packageManager.getLaunchIntentForPackage(packageName)
        if (intent != null) {
            context.startActivity(intent)
        } else {
            Toast.makeText(context, "Cannot open application", Toast.LENGTH_SHORT).show()
        }
    } catch (e: Exception) {
        Toast.makeText(context, "Error opening application", Toast.LENGTH_SHORT).show()
    }
}