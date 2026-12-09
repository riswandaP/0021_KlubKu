package com.example.klubku.repositori

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("sesi_login")

data class Token(val access: String, val refresh: String, val role: String)

class SessionStore(private val context: Context) {
    private val access = stringPreferencesKey("access")
    private val refresh = stringPreferencesKey("refresh")
    private val role = stringPreferencesKey("role")

    // null berarti belum login
    val token = context.dataStore.data.map { p ->
        val a = p[access]
        val r = p[refresh]
        if (a == null || r == null) null else Token(a, r, p[role] ?: "anggota")
    }

    suspend fun ambil() = token.first()

    suspend fun simpan(t: Token) {
        context.dataStore.edit {
            it[access] = t.access
            it[refresh] = t.refresh
            it[role] = t.role
        }
    }

    suspend fun hapus() {
        context.dataStore.edit { it.clear() }
    }
}
