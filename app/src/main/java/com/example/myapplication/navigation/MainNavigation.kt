package com.example.myapplication.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.ui.HomeScreen
import com.example.myapplication.feature.home.ui.widgets.MiniPlayerBar
import com.example.myapplication.feature.more.ui.MoreScreen
import com.example.myapplication.feature.more.ui.MoreUiState
import com.example.myapplication.feature.playlist.ui.PlaylistScreen
import com.example.myapplication.feature.search.ui.SearchScreen

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel()

    // ✅ 상태는 Scaffold 바깥에서 수집 (안정적)
    val s by homeViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            Column {
                s.currentTrack?.let { track ->
                    MiniPlayerBar(
                        track = track,
                        isPlaying = s.isPlaying,
                        onPlayPauseClick = { homeViewModel.togglePlayback() },
                        onNextClick = { homeViewModel.playNext() },     // ← 너의 ViewModel API에 맞게
                        onPrevClick = { homeViewModel.playPrevious() }, // ← 너의 ViewModel API에 맞게
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
                    )
                }

                // ✅ 하단 네비게이션 바
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination

                    NavDestination.bottomNavItems.forEach { destination ->
                        val isSelected = currentDestination?.hierarchy?.any {
                            it.route == destination.route
                        } == true

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) {
                                        destination.selectedIcon
                                    } else {
                                        destination.unselectedIcon
                                    },
                                    contentDescription = destination.title
                                )
                            },
                            label = { Text(destination.title) },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(destination.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavDestination.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(NavDestination.Home.route) {
                HomeScreen(viewModel = homeViewModel)
            }

            composable(NavDestination.Search.route) {
                SearchScreen()
            }

            composable(NavDestination.Playlist.route) {
                PlaylistScreen()
            }

            composable(NavDestination.More.route) {
                // 바깥에서 수집한 s를 사용해 로그인 여부 전달
                MoreScreen(
                    uiState = MoreUiState(isLoggedIn = s.isLoggedIn),
                    onLoginClick = { navController.navigate("login") } // 실제 로그인 라우트명으로 교체 가능
                )
            }

            // 필요 시: 로그인 라우트 등록
            // composable("login") { LoginScreen(...) }
        }
    }
}