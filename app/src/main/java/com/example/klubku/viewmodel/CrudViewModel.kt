package com.example.klubku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klubku.modeldata.*
import com.example.klubku.repositori.CrudRepositori
import com.google.gson.JsonObject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class CrudState<T>(
    val q: String = "",
    val daftar: List<T> = emptyList(),
    val item: T? = null,
    val form: Map<String, String> = emptyMap(),
    val loading: Boolean = false,
    val pesan: String? = null,
    val selesai: Boolean = false
)

open class CrudViewModel<T>(private val repo: CrudRepositori<T>) : ViewModel() {
    private val _state = MutableStateFlow(CrudState<T>())
    val state = _state.asStateFlow()
    private var job: Job? = null

    fun cari(q: String = _state.value.q) {
        _state.update { it.copy(q = q) }
        jalankan { val hasil = repo.cari(q); _state.update { it.copy(daftar = hasil) } }
    }

    fun muat(id: Int, keForm: ((T) -> Map<String, String>)? = null) = jalankan {
        val x = repo.satu(id)
        _state.update { it.copy(item = x, form = keForm?.invoke(x) ?: it.form) }
    }

    fun isi(kunci: String, nilai: String) =
        _state.update { it.copy(form = it.form + (kunci to nilai), pesan = null) }

    fun pesan(teks: String) = _state.update { it.copy(pesan = teks) }

    fun simpan(id: Int?, data: JsonObject) = jalankan {
        repo.simpan(id, data)
        _state.update { it.copy(selesai = true) }
    }

    fun hapus(id: Int) = jalankan {
        repo.hapus(id)
        _state.update { it.copy(selesai = true) }
    }

    private fun jalankan(aksi: suspend () -> Unit) {
        job?.cancel()
        job = viewModelScope.launch {
            _state.update { it.copy(loading = true, pesan = null) }
            try {
                aksi()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                pesan(pesanError(e))
            }
            _state.update { it.copy(loading = false) }
        }
    }
}

class AnggotaViewModel(repo: CrudRepositori<Anggota>) : CrudViewModel<Anggota>(repo)
class SesiViewModel(repo: CrudRepositori<SesiLatihan>) : CrudViewModel<SesiLatihan>(repo)
class PresensiViewModel(repo: CrudRepositori<Presensi>) : CrudViewModel<Presensi>(repo)
class InventarisViewModel(repo: CrudRepositori<Inventaris>) : CrudViewModel<Inventaris>(repo)
class PemakaianViewModel(repo: CrudRepositori<Pemakaian>) : CrudViewModel<Pemakaian>(repo)
