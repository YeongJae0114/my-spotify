package com.example.myapplication.core.di

import android.content.Context
import com.example.myapplication.BuildConfig
import com.example.myapplication.data.auth.AuthApi
import com.example.myapplication.data.auth.TokenStore
import com.example.myapplication.data.auth.network.AuthHeaderInterceptor
import com.example.myapplication.data.auth.network.TokenAuthenticator
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceLocator {
    fun provideAuthApi(context: Context): Pair<AuthApi, TokenStore> {
        val tokenStore = TokenStore(context.applicationContext)

        val logging = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
            else HttpLoggingInterceptor.Level.NONE
        }

        // 임시 Retrofit 인스턴스(Authenticator 내부 refresh 호출용)
        val baseRetrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val baseAuthApi = baseRetrofit.create(AuthApi::class.java)

        val client = OkHttpClient.Builder()
            .addInterceptor(AuthHeaderInterceptor(tokenStore))
            .authenticator(TokenAuthenticator(tokenStore, baseAuthApi))
            .addInterceptor(logging)
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val authApi = retrofit.create(AuthApi::class.java)
        return authApi to tokenStore
    }
}