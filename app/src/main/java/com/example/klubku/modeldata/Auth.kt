package com.example.klubku.modeldata

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val nama: String = "",
    val email: String = "",
    val password: String = "",
    val angkatan: String = "",
    @SerializedName("no_hp") val noHp: String = ""
)

data class LoginRequest(val email: String, val password: String)

data class LoginResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("refresh_token") val refreshToken: String,
    val role: String
)

data class RefreshRequest(@SerializedName("refresh_token") val refreshToken: String)
data class TokenResponse(@SerializedName("access_token") val accessToken: String)

data class User(
    val id: Int,
    val nama: String,
    val email: String,
    val role: String,
    val angkatan: String,
    @SerializedName("no_hp") val noHp: String
)
