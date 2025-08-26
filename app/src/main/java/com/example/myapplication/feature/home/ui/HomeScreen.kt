package com.example.myapplication.feature.home.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.core.design.theme.MelonAppTheme
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.ui.sections.BannerRow
import com.example.myapplication.feature.home.ui.sections.ChartSection
import com.example.myapplication.feature.home.ui.sections.ThemePlaylistRow
import com.example.myapplication.feature.home.ui.widgets.MiniPlayerBar
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.WindowInsets

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = "Melon",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "지금 듣기 좋은 곡을 모았어요",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            colors = TopAppBarDefaults.largeTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.surface,
                scrolledContainerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp),
                titleContentColor = MaterialTheme.colorScheme.onSurface
            ),
            windowInsets = WindowInsets(0)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(bottom = if (uiState.currentTrack != null) 80.dp else 16.dp)
        ) {
            item(key = "banner") {
                BannerRow(banners = uiState.banners)
            }

            item(key = "chart") {
                ChartSection(
                    tracks = uiState.topCharts,
                    onTrackClick = { viewModel.playTrack(it) }
                )
            }

            item(key = "theme") {
                ThemePlaylistRow(playlists = uiState.themePlaylists)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    MelonAppTheme {
        HomeScreen()
    }
}