package com.example.klubku.modeldata

import com.google.gson.annotations.SerializedName

data class Anggota(
    val id: Int, val nama: String, val email: String, val angkatan: String,
    @SerializedName("no_hp") val noHp: String,
    @SerializedName("status_aktif") val statusAktif: Boolean
)

data class SesiLatihan(
    val id: Int, val judul: String, val tanggal: String,
    @SerializedName("jam_mulai") val jamMulai: String,
    @SerializedName("jam_selesai") val jamSelesai: String,
    val lokasi: String, val catatan: String?
)

data class Presensi(
    val id: Int, @SerializedName("sesi_id") val sesiId: Int, val nama: String, val judul: String,
    val status: String, val keterangan: String?,
    @SerializedName("waktu_checkin") val waktuCheckin: String?
)

data class Inventaris(
    val id: Int, val nama: String, val kategori: String, val jenis: String, val stok: Int,
    @SerializedName("jumlah_rusak") val jumlahRusak: Int, val keterangan: String?
)

data class Pemakaian(
    val id: Int, @SerializedName("sesi_id") val sesiId: Int,
    @SerializedName("inventaris_id") val inventarisId: Int,
    val jumlah: Int, val catatan: String?,
    @SerializedName("nama_inventaris") val namaInventaris: String,
    @SerializedName("judul_sesi") val judulSesi: String
)
