package com.example.myapplication.data.auth.network

import android.util.Log
import com.example.myapplication.data.auth.TokenStore
import com.example.myapplication.data.auth.AuthApi
import com.example.myapplication.data.auth.dto.RefreshRequest
import kotlinx.coroutines.runBlocking
import okhttp3.*

class AuthHeaderInterceptor(private val tokenStore: TokenStore) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val access = runBlocking { tokenStore.getAccess() } // 짧게 block (OkHttp thread)
        val newReq = if (!access.isNullOrBlank()) {
            original.newBuilder()
                .addHeader("Authorization", "Bearer $access")
                .build()
        } else original
        return chain.proceed(newReq)
    }
}

class TokenAuthenticator(
    private val tokenStore: TokenStore,
    private val authApi: AuthApi
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        // 무한루프 방지: 이미 재시도한 요청이면 중단
        if (responseCount(response) >= 1) return null

        val newTokens = runBlocking {
            val refresh = tokenStore.getRefresh() ?: return@runBlocking null
            try {
                val res = authApi.refresh(RefreshRequest(refresh))
                if (res.isSuccessful) {
                    val body = res.body() ?: return@runBlocking null
                    tokenStore.save(body.accessToken, body.refreshToken)
                    body
                } else null
            } catch (e: Exception) {
                Log.e("TokenAuthenticator", "refresh failed", e)
                null
            }
        } ?: return null

        // 새 토큰으로 원래 요청 재작성
        return response.request.newBuilder()
            .removeHeader("Authorization")
            .addHeader("Authorization", "Bearer ${newTokens.accessToken}")
            .build()
    }

    private fun responseCount(response: Response): Int {
        var r: Response? = response
        var count = 0
        while (r != null) { count++; r = r.priorResponse }
        return count
    }
}