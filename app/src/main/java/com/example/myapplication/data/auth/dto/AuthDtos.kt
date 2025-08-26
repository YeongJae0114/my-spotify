package com.example.myapplication.data.auth.dto

data class LoginRequest(val email: String, val password: String)

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long? = null // 초 단위 유효기간(선택)
)

data class RefreshRequest(val refreshToken: String)
data class RefreshResponse(val accessToken: String, val refreshToken: String)