package com.example.klubku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klubku.modeldata.User
import com.example.klubku.repositori.AuthRepositori
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ProfilState(val user: User? = null, val pesan: String? = null)

class ProfilViewModel(private val repo: AuthRepositori) : ViewModel() {
    private val _state = MutableStateFlow(ProfilState())
    val state = _state.asStateFlow()

    fun muat() {
        _state.value = ProfilState()
        viewModelScope.launch {
            _state.value = try {
                ProfilState(user = repo.profil())
            } catch (e: Exception) {
                ProfilState(pesan = pesanError(e))
            }
        }
    }
}
