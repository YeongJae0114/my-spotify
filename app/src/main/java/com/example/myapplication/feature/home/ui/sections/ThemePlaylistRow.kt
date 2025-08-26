package com.example.myapplication.feature.home.ui.sections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.feature.home.presentation.PlaylistUi
import com.example.myapplication.feature.home.presentation.HomeViewModel
import com.example.myapplication.feature.home.ui.widgets.RectTile
import com.example.myapplication.feature.home.ui.widgets.SectionHeader
import com.example.myapplication.core.design.theme.MelonAppTheme

@Composable
fun ThemePlaylistRow(
    playlists: List<PlaylistUi>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        SectionHeader(title = "🎯 테마별 플레이리스트")

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(playlists, key = { it.id }) { playlist ->
                RectTile(
                    title = playlist.title,
                    subtitle = playlist.subtitle,
                    backgroundColor = playlist.backgroundColor,
                    width = 140.dp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ThemePlaylistRowPreview() {
    MelonAppTheme {
        ThemePlaylistRow(playlists = HomeViewModel.createSampleThemePlaylists())
    }
}