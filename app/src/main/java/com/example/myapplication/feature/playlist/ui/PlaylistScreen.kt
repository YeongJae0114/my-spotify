package com.example.myapplication.feature.playlist.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.feature.home.ui.widgets.RectTile
import com.example.myapplication.feature.home.ui.widgets.SectionHeader
import com.example.myapplication.feature.playlist.presentation.PlaylistViewModel
import com.example.myapplication.core.design.theme.MelonAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistScreen(
    viewModel: PlaylistViewModel = viewModel()
) {
    val playlists by viewModel.playlists.collectAsState()
    val myPlaylists by viewModel.myPlaylists.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        TopAppBar(
            title = { Text("플레이리스트") },
            actions = {
                IconButton(onClick = { viewModel.createPlaylist() }) {
                    Icon(Icons.Default.Add, contentDescription = "플레이리스트 생성")
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // 내 플레이리스트
            if (myPlaylists.isNotEmpty()) {
                item {
                    Column {
                        SectionHeader(title = "내 플레이리스트")
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier
                                .height(300.dp)
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(myPlaylists, key = { it.id }) { playlist ->
                                RectTile(
                                    title = playlist.title,
                                    subtitle = "${playlist.trackCount}곡",
                                    backgroundColor = playlist.backgroundColor,
                                    width = 160.dp
                                )
                            }
                        }
                    }
                }
            }

            // 추천 플레이리스트
            item {
                Column {
                    SectionHeader(title = "추천 플레이리스트")
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .height(400.dp)
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(playlists, key = { it.id }) { playlist ->
                            RectTile(
                                title = playlist.title,
                                subtitle = playlist.subtitle,
                                backgroundColor = playlist.backgroundColor,
                                width = 160.dp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlaylistScreenPreview() {
    MelonAppTheme {
        PlaylistScreen()
    }
}