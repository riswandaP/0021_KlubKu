package com.example.klubku.repositori

import com.example.klubku.modeldata.Presensi
import com.example.klubku.modeldata.SesiLatihan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class RekapRepositori(filesDir: File) {
    private val folder = File(filesDir, "rekap")

    suspend fun simpan(sesi: SesiLatihan, data: List<Presensi>): String = withContext(Dispatchers.IO) {
        folder.mkdirs()
        val judul = sesi.judul.replace(Regex("[^A-Za-z0-9]+"), "_").take(50)
        val tanggal = sesi.tanggal.split("-").reversed().joinToString("-")
        val nama = "${judul}_$tanggal.csv"
        fun sel(v: String) = "\"${v.replace("\"", "\"\"")}\""
        val isi = buildString {
            appendLine("nama,status,waktu_checkin,keterangan")
            data.forEach { p ->
                appendLine(listOf(p.nama, p.status, p.waktuCheckin.orEmpty(), p.keterangan.orEmpty())
                    .joinToString(",") { sel(it) })
            }
        }
        try { File(folder, nama).writeText(isi) } catch (e: java.io.IOException) { error("tulis gagal") }
        nama
    }

    suspend fun daftar(): List<String> = withContext(Dispatchers.IO) {
        folder.list()?.sorted() ?: emptyList()
    }

    suspend fun baca(nama: String): String = withContext(Dispatchers.IO) {
        try { File(folder, nama).readText() } catch (e: java.io.IOException) { error("baca gagal") }
    }
}
