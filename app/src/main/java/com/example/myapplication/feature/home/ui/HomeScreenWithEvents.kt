package com.example.myapplication.feature.home.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.feature.home.presentation.HomeUiEvent
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.ui.sections.BannerRow
import com.example.myapplication.feature.home.ui.sections.ChartSection
import com.example.myapplication.feature.home.ui.sections.ThemePlaylistRow
import com.example.myapplication.feature.home.ui.widgets.MiniPlayerBar
import com.example.myapplication.core.design.theme.MelonAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenWithEvents(
    viewModel: HomeViewModel = viewModel(),
    onEvent: (HomeUiEvent) -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("멜론 홈") },
                actions = {
                    TextButton(
                        onClick = {
                            viewModel.toggleLogin()
                            onEvent(HomeUiEvent.ToggleLogin)
                        }
                    ) {
                        Row {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (uiState.isLoggedIn) "로그아웃" else "로그인")
                        }
                    }
                }
            )
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item(key = "banner") {
                BannerRow(banners = uiState.banners)
            }

            item(key = "chart") {
                ChartSection(
                    tracks = uiState.topCharts,
                    onTrackClick = { track ->
                        viewModel.playTrack(track)
                        onEvent(HomeUiEvent.PlayTrack(track))
                    }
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
private fun HomeScreenWithEventsPreview() {
    MelonAppTheme {
        HomeScreenWithEvents()
    }
}