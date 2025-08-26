package com.example.myapplication.feature.more.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.core.design.theme.MelonAppTheme

data class MoreUiState(val isLoggedIn: Boolean)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoreScreen(
    uiState: MoreUiState,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(title = { Text("바로가기") })

        // 본문
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(12.dp))

            val statusText = if (uiState.isLoggedIn) "로그인됨" else "로그인 필요"
            Text(statusText, style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(16.dp))

            if (!uiState.isLoggedIn) {
                Button(
                    onClick = onLoginClick,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("로그인") }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MoreScreenPreview_LoggedOut() {
    MelonAppTheme {
        MoreScreen(
            uiState = MoreUiState(isLoggedIn = false),
            onLoginClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MoreScreenPreview_LoggedIn() {
    MelonAppTheme {
        MoreScreen(
            uiState = MoreUiState(isLoggedIn = true),
            onLoginClick = {}
        )
    }
}