package com.example.myapplication.feature.home.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myapplication.core.design.theme.MelonAppTheme

@Composable
fun RectTile(
    title: String,
    subtitle: String,
    backgroundColor: Color,
    width: Dp,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(width),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                backgroundColor.copy(alpha = 0.3f),
                                backgroundColor.copy(alpha = 0.1f)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                when {
                    title.contains("출근") -> Text("🚇", style = MaterialTheme.typography.titleLarge)
                    title.contains("집중") -> Text("📚", style = MaterialTheme.typography.titleLarge)
                    title.contains("운동") -> Text("💪", style = MaterialTheme.typography.titleLarge)
                    title.contains("잠") -> Text("😴", style = MaterialTheme.typography.titleLarge)
                    title.contains("카페") -> Text("☕", style = MaterialTheme.typography.titleLarge)
                    else -> Text("🎵", style = MaterialTheme.typography.titleLarge)
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RectTilePreview() {
    MelonAppTheme {
        RectTile(
            title = "출근길 추천",
            subtitle = "힘찬 하루의 시작",
            backgroundColor = Color(0xFF22C55E),
            width = 140.dp
        )
    }
}