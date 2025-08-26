package com.example.myapplication.feature.home.presentation

sealed interface HomeUiEvent {
    data object ToggleLogin : HomeUiEvent
    data object TogglePlayback : HomeUiEvent
    data class PlayTrack(val track: TrackUi) : HomeUiEvent
    data class SelectPlaylist(val playlist: PlaylistUi) : HomeUiEvent
    data class SelectBanner(val banner: BannerUi) : HomeUiEvent
}