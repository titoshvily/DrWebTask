package com.titoshvily.drwebtask.presentation.common



import android.graphics.drawable.Drawable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.size.Size

@Composable
fun AppIcon(
    icon: Drawable?,
    appName: String,
    modifier: Modifier = Modifier
) {
    if (icon != null) {

        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(icon)
                .size(Size.ORIGINAL)
                .build(),
            contentDescription = "App icon",
            modifier = modifier.size(64.dp)
        )
    } else {
        // Fallback иконка
        Box(
            modifier = modifier
                .size(64.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = appName.take(2).uppercase(),
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}