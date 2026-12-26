package com.example.klubku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klubku.modeldata.*
import com.example.klubku.repositori.CrudRepositori
import com.example.klubku.repositori.RekapRepositori
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RekapState(
    val q: String = "",
    val daftar: List<String> = emptyList(),
    val isi: String = "",
    val loading: Boolean = false,
    val pesan: String? = null
)

class RekapViewModel(
    private val rekap: RekapRepositori,
    private val presensi: CrudRepositori<Presensi>
) : ViewModel() {
    private val _state = MutableStateFlow(RekapState())
    val state = _state.asStateFlow()

    fun cari(q: String) = _state.update { it.copy(q = q) }

    fun ekspor(sesi: SesiLatihan) = jalankan {
        val data = presensi.cari("").filter { it.sesiId == sesi.id }
        if (data.isEmpty()) RekapState(pesan = "Sesi ini belum memiliki data presensi")
        else RekapState(pesan = "Tersimpan: ${rekap.simpan(sesi, data)}")
    }

    fun muatDaftar() = jalankan {
        RekapState(q = _state.value.q, daftar = rekap.daftar())
    }

    fun baca(nama: String) = jalankan {
        RekapState(isi = rekap.baca(nama))
    }

    private fun jalankan(aksi: suspend () -> RekapState) {
        viewModelScope.launch {
            _state.update { it.copy(loading = true, pesan = null) }
            _state.value = try {
                aksi().copy(loading = false)
            } catch (e: IllegalStateException) {
                _state.value.copy(loading = false, pesan = "Gagal membaca atau menulis file")
            } catch (e: Exception) {
                _state.value.copy(loading = false, pesan = pesanError(e))
            }
        }
    }
}
