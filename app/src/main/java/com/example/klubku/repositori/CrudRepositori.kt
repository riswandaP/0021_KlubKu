package com.example.klubku.repositori

import com.example.klubku.apiservice.CrudService
import com.example.klubku.modeldata.*
import com.google.gson.JsonObject

interface CrudRepositori<T> {
    suspend fun cari(q: String): List<T>
    suspend fun satu(id: Int): T
    suspend fun simpan(id: Int?, data: JsonObject)
    suspend fun hapus(id: Int)
}

class AnggotaRepositori(private val api: CrudService) : CrudRepositori<Anggota> {
    override suspend fun cari(q: String) = api.cariAnggota(q)
    override suspend fun satu(id: Int) = api.anggota(id)
    override suspend fun simpan(id: Int?, data: JsonObject) {
        if (id == null) api.tambahAnggota(data) else api.ubahAnggota(id, data)
    }
    override suspend fun hapus(id: Int) { api.hapusAnggota(id) }
}

class SesiRepositori(private val api: CrudService) : CrudRepositori<SesiLatihan> {
    override suspend fun cari(q: String) = api.cariSesi(q)
    override suspend fun satu(id: Int) = api.sesi(id)
    override suspend fun simpan(id: Int?, data: JsonObject) {
        if (id == null) api.tambahSesi(data) else api.ubahSesi(id, data)
    }
    override suspend fun hapus(id: Int) { api.hapusSesi(id) }
}

class PresensiRepositori(private val api: CrudService) : CrudRepositori<Presensi> {
    override suspend fun cari(q: String) = api.cariPresensi(q)
    override suspend fun satu(id: Int) = api.satuPresensi(id)
    override suspend fun simpan(id: Int?, data: JsonObject) {
        if (id == null) api.tambahPresensi(data) else api.ubahPresensi(id, data)
    }
    override suspend fun hapus(id: Int) { api.hapusPresensi(id) }
}

class InventarisRepositori(private val api: CrudService) : CrudRepositori<Inventaris> {
    override suspend fun cari(q: String) = api.cariInventaris(q)
    override suspend fun satu(id: Int) = api.satuInventaris(id)
    override suspend fun simpan(id: Int?, data: JsonObject) {
        if (id == null) api.tambahInventaris(data) else api.ubahInventaris(id, data)
    }
    override suspend fun hapus(id: Int) { api.hapusInventaris(id) }
}

class PemakaianRepositori(private val api: CrudService) : CrudRepositori<Pemakaian> {
    override suspend fun cari(q: String) = api.cariPemakaian(q)
    override suspend fun satu(id: Int) = api.satuPemakaian(id)
    override suspend fun simpan(id: Int?, data: JsonObject) {
        if (id == null) api.tambahPemakaian(data) else api.ubahPemakaian(id, data)
    }
    override suspend fun hapus(id: Int) { api.hapusPemakaian(id) }
}
