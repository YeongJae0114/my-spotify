package com.example.myapplication.feature.home.presentation

import androidx.lifecycle.ViewModel
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel : ViewModel() {

    // 재생 큐는 한 번만 생성해서 보관
    private val charts: List<TrackUi> = createSampleTopCharts()

    // 현재 재생 인덱스 (-1이면 재생 안 함)
    private var currentIndex: Int = -1

    private val _uiState = MutableStateFlow(
        HomeUiState(
            isLoggedIn = false,
            banners = createSampleBanners(),
            topCharts = charts,          // 같은 리스트 참조
            themePlaylists = createSampleThemePlaylists(),
            currentTrack = null,         // 처음엔 곡 없음 → 미니플레이어 숨김
            isPlaying = false
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    // 로그인 토글 (데모)
    fun toggleLogin() = _uiState.update { it.copy(isLoggedIn = !it.isLoggedIn) }

    // 재생/일시정지 토글
    fun togglePlayback() {
        // 곡이 없으면 아무것도 안 함(원하면 첫 곡 자동 재생 로직을 추가)
        if (currentIndex == -1) return
        _uiState.update { it.copy(isPlaying = !it.isPlaying) }
    }

    // 특정 곡 재생 (인덱스 추적 + 상태 갱신)
    fun playTrack(track: TrackUi) {
        val idx = charts.indexOfFirst { it.id == track.id }
        if (idx == -1) return
        currentIndex = idx
        _uiState.update {
            it.copy(
                currentTrack = charts[currentIndex],
                isPlaying = true
            )
        }
    }

    // 다음 곡
    fun playNext() {
        if (charts.isEmpty()) return
        if (currentIndex == -1) {
            // 아직 시작 안 했으면 첫 곡부터
            currentIndex = 0
        } else {
            currentIndex = (currentIndex + 1) % charts.size
        }
        _uiState.update {
            it.copy(
                currentTrack = charts[currentIndex],
                isPlaying = true
            )
        }
    }

    // 이전 곡
    fun playPrevious() {
        if (charts.isEmpty()) return
        if (currentIndex == -1) {
            // 아직 시작 안 했으면 마지막 곡부터
            currentIndex = charts.lastIndex
        } else {
            currentIndex = if (currentIndex - 1 < 0) charts.lastIndex else currentIndex - 1
        }
        _uiState.update {
            it.copy(
                currentTrack = charts[currentIndex],
                isPlaying = true
            )
        }
    }

    // 재생 멈추고 미니플레이어 숨기기(옵션)
    fun stopPlayback() {
        currentIndex = -1
        _uiState.update {
            it.copy(currentTrack = null, isPlaying = false)
        }
    }

    companion object {
        // ↓ 아래 샘플 데이터는 데모라 ViewModel에 두었지만,
        // 실제 앱에선 Repository/UseCase로 이동하고,
        // Color는 UI 레이어(테마/리소스)로 빼는 게 좋다.
        fun createSampleBanners(): List<BannerUi> = listOf(
            BannerUi(
                "1",
                "신곡 발매",
                "이번 주 핫한 신곡",
                imageUrl = "https://your-cdn.com/images/banner1.jpg"
            ),
            BannerUi(
                "2",
                "겨울 특집",
                "따뜻한 겨울 플레이리스트",
                imageUrl = "https://img.freepik.com/free-photo/woman-holding-headphones-head-sitting-couch-near-christmas-lights_23-2148397205.jpg?t=st=1755180267~exp=1755183867~hmac=3b17e9a9dbe6525cc10f7402ccd842cf9b63e481acfa8ca0861ca0e8739f275d&w=2000"
            ),
            BannerUi(
                "3",
                "발라드 모음",
                "감성 발라드 베스트",
                imageUrl = "https://your-cdn.com/images/banner3.jpg"
            ),
            BannerUi(
                "4",
                "K-POP 차트",
                "글로벌 K-POP 인기곡",
                imageUrl = "https://your-cdn.com/images/banner4.jpg"
            )
        )

        fun createSampleTopCharts(): List<TrackUi> = listOf(
            TrackUi("1", "Perfect Night", "LE SSERAFIM", rank = 1),
            TrackUi("2", "God is a Woman", "Ariana Grande", rank = 2),
            TrackUi("3", "Seven (feat. Latto)", "Jung Kook", rank = 3),
            TrackUi("4", "Super Shy", "NewJeans", rank = 4),
            TrackUi("5", "UNFORGIVEN", "LE SSERAFIM", rank = 5),
            TrackUi("6", "Drama", "aespa", rank = 6),
            TrackUi("7", "Get Up", "NewJeans", rank = 7),
            TrackUi("8", "CRAZY", "LE SSERAFIM", rank = 8),
            TrackUi("9", "Paint The Town Red", "Doja Cat", rank = 9),
            TrackUi("10", "Flowers", "Miley Cyrus", rank = 10)
        )

        fun createSampleThemePlaylists(): List<PlaylistUi> = listOf(
            PlaylistUi("1", "출근길 추천", "힘찬 하루의 시작", Color(0xFF22C55E)),
            PlaylistUi("2", "집중할 때", "업무/공부 BGM", Color(0xFF3B82F6)),
            PlaylistUi("3", "운동할 때", "파워풀한 운동 음악", Color(0xFFEF4444)),
            PlaylistUi("4", "잠들기 전", "편안한 휴식", Color(0xFF8B5CF6)),
            PlaylistUi("5", "카페 분위기", "여유로운 카페음악", Color(0xFF84CC16))
        )
    }
}