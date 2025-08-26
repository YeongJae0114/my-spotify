package com.example.myapplication.feature.playlist.presentation

import androidx.lifecycle.ViewModel
import androidx.compose.ui.graphics.Color
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.presentation.PlaylistUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PlaylistViewModel : ViewModel() {

    private val _playlists = MutableStateFlow(HomeViewModel.createSampleThemePlaylists())
    val playlists: StateFlow<List<PlaylistUi>> = _playlists.asStateFlow()

    private val _myPlaylists = MutableStateFlow(createMyPlaylists())
    val myPlaylists: StateFlow<List<PlaylistUi>> = _myPlaylists.asStateFlow()

    fun createPlaylist() {
        val newPlaylist = PlaylistUi(
            id = "my_${System.currentTimeMillis()}",
            title = "새 플레이리스트",
            subtitle = "0곡",
            backgroundColor = Color(0xFF6366F1)
        )
        _myPlaylists.value = _myPlaylists.value + newPlaylist
    }

    private fun createMyPlaylists(): List<PlaylistUi> = listOf(
        PlaylistUi("my1", "내가 좋아하는 노래", "15곡", Color(0xFFEC4899)),
        PlaylistUi("my2", "드라이브 음악", "23곡", Color(0xFF8B5CF6))
    )
}