package com.example.myapplication.data.auth

import com.example.myapplication.data.auth.dto.LoginRequest
import com.example.myapplication.core.di.ServiceLocator

class AuthRepository(private val api: AuthApi, private val store: TokenStore) {
    suspend fun login(email: String, password: String): Result<Unit> {
        val res = api.login(LoginRequest(email, password))
        if (!res.isSuccessful) {
            return Result.failure(IllegalStateException("HTTP ${res.code()}"))
        }
        val body = res.body() ?: return Result.failure(IllegalStateException("empty body"))
        store.save(body.accessToken, body.refreshToken)
        return Result.success(Unit)
    }

    suspend fun logout() { store.clear() }
}
