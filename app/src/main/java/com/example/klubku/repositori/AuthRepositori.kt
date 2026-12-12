package com.example.klubku.repositori

import com.example.klubku.apiservice.ApiService
import com.example.klubku.modeldata.*

class AuthRepositori(private val api: ApiService, private val store: SessionStore) {
    val token = store.token

    suspend fun register(data: RegisterRequest) = api.register(data)

    suspend fun login(email: String, password: String) {
        val r = api.login(LoginRequest(email, password))
        store.simpan(Token(r.accessToken, r.refreshToken, r.role))
    }

    suspend fun profil() = api.me()

    // Token lokal tetap dihapus walaupun server tidak terjangkau
    suspend fun logout() {
        try {
            store.ambil()?.let { api.logout(RefreshRequest(it.refresh)) }
        } catch (e: Exception) {
        } finally {
            store.hapus()
        }
    }
}
