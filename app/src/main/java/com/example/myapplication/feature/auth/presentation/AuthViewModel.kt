package com.example.myapplication.feature.auth.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.auth.AuthRepository
import com.example.myapplication.data.auth.AuthApi
import com.example.myapplication.data.auth.TokenStore
import com.example.myapplication.core.di.ServiceLocator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(app: Application) : AndroidViewModel(app) {

    // ❗프로퍼티는 개별 선언
    private lateinit var api: AuthApi
    private lateinit var store: TokenStore
    private lateinit var repo: AuthRepository

    private val _ui = MutableStateFlow(LoginUiState())
    val ui: StateFlow<LoginUiState> = _ui

    var currentUserEmail: String? = null
        private set

    init {
        // ✅ 구조분해는 로컬에서만 허용 → init 안에서 OK
        val (a, s) = ServiceLocator.provideAuthApi(app)
        api = a
        store = s
        repo = AuthRepository(api, store)
    }

    fun updateEmail(v: String) { _ui.value = _ui.value.copy(email = v) }
    fun updatePassword(v: String) { _ui.value = _ui.value.copy(password = v) }

    fun login(onResult: (Boolean) -> Unit) {
        val state = _ui.value
        val email = state.email
        val pw = state.password

        viewModelScope.launch {
            _ui.value = state.copy(loading = true, error = null)
            val result = repo.login(email, pw)
            _ui.value = _ui.value.copy(loading = false)

            if (result.isSuccess) {
                currentUserEmail = email
                onResult(true)
            } else {
                _ui.value = _ui.value.copy(
                    error = result.exceptionOrNull()?.message ?: "로그인 실패"
                )
                onResult(false)
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            store.clear()
            currentUserEmail = null
            _ui.value = LoginUiState()
        }
    }
}