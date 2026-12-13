package com.example.klubku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klubku.modeldata.RegisterRequest
import com.example.klubku.repositori.AuthRepositori
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthState(
    val form: RegisterRequest = RegisterRequest(),
    val loading: Boolean = false,
    val pesan: String? = null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val pernahSubmit: Boolean = false
)

class AuthViewModel(private val repo: AuthRepositori) : ViewModel() {
    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    fun ubah(form: RegisterRequest) = _state.update { lama ->
        val errors = lama.fieldErrors.toMutableMap()
        if (lama.pernahSubmit) {
            if (form.nama != lama.form.nama) {
                errors.remove("nama")
                Validasi.nama(form.nama)?.let { errors["nama"] = it }
            }
            if (form.angkatan != lama.form.angkatan) {
                errors.remove("angkatan")
                Validasi.angkatan(form.angkatan)?.let { errors["angkatan"] = it }
            }
            if (form.noHp != lama.form.noHp) {
                errors.remove("no_hp")
                Validasi.noHp(form.noHp)?.let { errors["no_hp"] = it }
            }
            if (form.email != lama.form.email) {
                errors.remove("email")
                Validasi.email(form.email)?.let { errors["email"] = it }
            }
            if (form.password != lama.form.password) {
                errors.remove("password")
                Validasi.password(form.password, wajib = true)?.let { errors["password"] = it }
            }
        } else {
            if (form.nama != lama.form.nama) errors.remove("nama")
            if (form.angkatan != lama.form.angkatan) errors.remove("angkatan")
            if (form.noHp != lama.form.noHp) errors.remove("no_hp")
            if (form.email != lama.form.email) errors.remove("email")
            if (form.password != lama.form.password) errors.remove("password")
        }
        lama.copy(form = form, pesan = null, fieldErrors = errors)
    }

    fun ubahLogin(form: RegisterRequest) = _state.update { lama ->
        val errors = lama.fieldErrors.toMutableMap()
        if (form.email != lama.form.email) {
            errors.remove("email")
            if (lama.pernahSubmit) Validasi.email(form.email)?.let { errors["email"] = it }
        }
        if (form.password != lama.form.password) {
            errors.remove("password")
            if (lama.pernahSubmit && form.password.isEmpty()) errors["password"] = "Password wajib diisi"
        }
        lama.copy(form = form, pesan = null, fieldErrors = errors)
    }

    fun login() {
        val f = _state.value.form
        val errors = buildMap {
            Validasi.email(f.email)?.let { put("email", it) }
            if (f.password.isEmpty()) put("password", "Password wajib diisi")
        }
        if (errors.isNotEmpty()) {
            val ringkas = if (errors.size == 1) errors.values.first() else "Periksa kembali email dan password Anda"
            _state.update { it.copy(fieldErrors = errors, pesan = ringkas, pernahSubmit = true) }
            return
        }
        jalankan {
            repo.login(f.email.trim(), f.password)
            _state.value = AuthState()
        }
    }

    fun register() {
        val f = _state.value.form
        val errors = buildMap {
            // Data Diri
            Validasi.nama(f.nama)?.let { put("nama", it) }
            Validasi.angkatan(f.angkatan)?.let { put("angkatan", it) }
            Validasi.noHp(f.noHp)?.let { put("no_hp", it) }
            // Keamanan Akun
            Validasi.email(f.email)?.let { put("email", it) }
            Validasi.password(f.password, wajib = true)?.let { put("password", it) }
        }
        if (errors.isNotEmpty()) {
            val ringkas = if (errors.size == 1) errors.values.first() else "Periksa kembali ${errors.size} kolom yang belum sesuai"
            _state.update { it.copy(fieldErrors = errors, pesan = ringkas, pernahSubmit = true) }
            return
        }
        jalankan(petakanErrorServer = true) {
            repo.register(
                RegisterRequest(
                    nama = f.nama.trim(),
                    email = f.email.trim(),
                    password = f.password,
                    angkatan = f.angkatan.trim(),
                    noHp = f.noHp.trim()
                )
            )
            _state.value = AuthState(pesan = "Akun dibuat. Silakan kembali dan login.")
        }
    }

    private fun petakanErrorServerKeField(pesan: String): Map<String, String> {
        val low = pesan.lowercase()
        return buildMap {
            when {
                low.contains("email") && low.contains("password") -> { /* biarkan di banner saja */ }
                low.contains("email") -> put("email", pesan)
                low.contains("password") -> put("password", pesan)
                low.contains("nama") -> put("nama", pesan)
                low.contains("angkatan") -> put("angkatan", pesan)
                low.contains("no_hp") || low.contains("no. hp") || low.contains("telepon") -> put("no_hp", pesan)
            }
        }
    }

    private fun pesan(teks: String) = _state.update { it.copy(pesan = teks) }

    private fun jalankan(petakanErrorServer: Boolean = false, aksi: suspend () -> Unit) {
        if (_state.value.loading) return
        _state.update { it.copy(loading = true, pesan = null, fieldErrors = emptyMap()) }
        viewModelScope.launch {
            try {
                aksi()
            } catch (e: Exception) {
                val msg = pesanError(e)
                if (petakanErrorServer) {
                    val mapped = petakanErrorServerKeField(msg)
                    _state.update { it.copy(pesan = msg, fieldErrors = mapped, pernahSubmit = true) }
                } else {
                    pesan(msg)
                }
            } finally {
                _state.update { it.copy(loading = false) }
            }
        }
    }
}
