// app/src/main/java/com/example/myapplication/feature/search/presentation/SearchViewModel.kt
package com.example.myapplication.feature.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.presentation.TrackUi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {

    private val _searchResults = MutableStateFlow<List<TrackUi>>(emptyList())
    val searchResults: StateFlow<List<TrackUi>> = _searchResults.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val allTracks = HomeViewModel.createSampleTopCharts()

    fun search(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        viewModelScope.launch {
            _isSearching.value = true
            // 실제 API 호출 시뮬레이션
            delay(500)

            val results = allTracks.filter { track ->
                track.title.contains(query, ignoreCase = true) ||
                        track.artist.contains(query, ignoreCase = true)
            }

            _searchResults.value = results
            _isSearching.value = false
        }
    }

    fun clearSearch() {
        _searchResults.value = emptyList()
    }

    fun playTrack(track: TrackUi) {
        // 트랙 재생 로직
    }
}