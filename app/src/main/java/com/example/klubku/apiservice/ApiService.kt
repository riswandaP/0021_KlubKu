package com.example.klubku.apiservice

import com.example.klubku.modeldata.*
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("auth/register") suspend fun register(@Body body: RegisterRequest): User
    @POST("auth/login") suspend fun login(@Body body: LoginRequest): LoginResponse
    @POST("auth/logout") suspend fun logout(@Body body: RefreshRequest)
    @GET("auth/me") suspend fun me(): User
}

// Dipakai OkHttp Authenticator, harus sinkron
interface RefreshService {
    @POST("auth/refresh") fun refresh(@Body body: RefreshRequest): Call<TokenResponse>
}
