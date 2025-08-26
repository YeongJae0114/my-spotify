package com.example.myapplication.feature.home.presentation

data class HomeUiState(
    val isLoggedIn: Boolean = false,
    val banners: List<BannerUi> = emptyList(),
    val topCharts: List<TrackUi> = emptyList(),
    val themePlaylists: List<PlaylistUi> = emptyList(),
    val currentTrack: TrackUi? = null,
    val isPlaying: Boolean = false
)

data class BannerUi(
    val id: String,
    val title: String,
    val subtitle: String,
    val imageUrl: String // Color 대신 이미지 경로
)

data class TrackUi(
    val id: String,
    val title: String,
    val artist: String,
    val albumArt: String? = null,
    val rank: Int? = null
)

data class PlaylistUi(
    val id: String,
    val title: String,
    val subtitle: String,
    val backgroundColor: androidx.compose.ui.graphics.Color,
    val trackCount: Int = 0
)