package com.example.klubku.view

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import com.example.klubku.modeldata.*
import com.example.klubku.viewmodel.Validasi
import com.google.gson.JsonObject

// Mengubah yyyy-MM-dd <-> dd-MM-yyyy
private fun balik(tanggal: String) = tanggal.split("-").reversed().joinToString("-")

private val namaBulanPendek = mapOf(
    "01" to "JAN", "02" to "FEB", "03" to "MAR", "04" to "APR",
    "05" to "MEI", "06" to "JUN", "07" to "JUL", "08" to "AGU",
    "09" to "SEP", "10" to "OKT", "11" to "NOV", "12" to "DES"
)

private fun waktu(iso: String?): String {
    if (iso.isNullOrBlank()) return "-"
    val tanggal = balik(iso.take(10))
    return if (iso.length >= 16) "$tanggal ${iso.substring(11, 16)}" else tanggal
}

// --- Anggota ---

val kolomAnggota = listOf(
    Kolom(
        "nama",
        "Nama",
        ikon = IkonKlubKu.Orang,
        placeholder = "Nama lengkap (huruf saja)",
        filterInput = Validasi::filterNama
    ),
    Kolom("email", "Email", KeyboardType.Email, ikon = IkonKlubKu.Email, placeholder = "nama@klubku.id"),
    Kolom(
        "password",
        "Password (kosongkan jika tidak diubah)",
        KeyboardType.Password,
        ikon = IkonKlubKu.Kunci,
        placeholder = "Buat password akun",
        bantuan = "Minimal 8 karakter saat tambah anggota baru"
    ),
    Kolom("angkatan", "Angkatan", KeyboardType.Number, ikon = IkonKlubKu.Angkatan, placeholder = "Contoh: 2024"),
    Kolom("no_hp", "No. HP", KeyboardType.Phone, ikon = IkonKlubKu.Telepon, placeholder = "08xxxxxxxxxx"),
    Kolom("status_aktif", "Akun aktif", saklar = true, bantuan = "Nonaktifkan jika anggota sudah tidak aktif")
)

fun formAnggota(a: Anggota) = mapOf(
    "nama" to a.nama, "email" to a.email, "angkatan" to a.angkatan,
    "no_hp" to a.noHp, "status_aktif" to a.statusAktif.toString()
)

fun validasiAnggota(f: Map<String, String>, baru: Boolean): Map<String, String> = buildMap {
    Validasi.nama(f["nama"].orEmpty())?.let { put("nama", it) }
    Validasi.email(f["email"].orEmpty())?.let { put("email", it) }
    Validasi.password(f["password"].orEmpty(), wajib = baru)?.let { put("password", it) }
    Validasi.angkatan(f["angkatan"].orEmpty())?.let { put("angkatan", it) }
    Validasi.noHp(f["no_hp"].orEmpty())?.let { put("no_hp", it) }
}

fun susunAnggota(f: Map<String, String>, baru: Boolean) = JsonObject().apply {
    val err = validasiAnggota(f, baru)
    require(err.isEmpty()) { err.values.first() }
    listOf("nama", "email", "angkatan", "no_hp").forEach { k -> addProperty(k, f[k].orEmpty().trim()) }
    val password = f["password"].orEmpty()
    if (baru || password.isNotEmpty()) addProperty("password", password)
    addProperty("status_aktif", f["status_aktif"] != "false")
}

fun barisAnggota(a: Anggota) = listOf(
    "Nama" to a.nama, "Email" to a.email, "Angkatan" to a.angkatan,
    "No. HP" to a.noHp, "Status" to if (a.statusAktif) "Aktif" else "Nonaktif"
)

fun ringkasAnggota(a: Anggota) = a.nama to "Angkatan ${a.angkatan}"

fun lencanaAnggota(a: Anggota) = LencanaItem(
    teksUtama = a.nama.trim().firstOrNull()?.uppercase() ?: "A",
    statusTeks = if (a.statusAktif) "Aktif" else "Nonaktif",
    statusAktif = a.statusAktif
)

fun ikonDetailAnggota(label: String): ImageVector? = when (label) {
    "Nama" -> IkonKlubKu.Orang
    "Email" -> IkonKlubKu.Email
    "Angkatan" -> IkonKlubKu.Angkatan
    "No. HP" -> IkonKlubKu.Telepon
    "Status" -> IkonKlubKu.Perisai
    else -> null
}

// --- Sesi Latihan ---

val kolomSesi = listOf(
    Kolom("judul", "Judul", ikon = IkonKlubKu.Kalender, placeholder = "Contoh: Latihan Rutin"),
    Kolom("tanggal", "Tanggal (dd-MM-yyyy)", ikon = IkonKlubKu.Kalender, placeholder = "25-12-2026"),
    Kolom("jam_mulai", "Jam mulai (HH:mm)", ikon = IkonKlubKu.Jam, placeholder = "16:00"),
    Kolom("jam_selesai", "Jam selesai (HH:mm)", ikon = IkonKlubKu.Jam, placeholder = "18:00"),
    Kolom("lokasi", "Lokasi", ikon = IkonKlubKu.Lokasi, placeholder = "GOR / Lapangan"),
    Kolom("catatan", "Catatan", ikon = IkonKlubKu.Catatan, placeholder = "Catatan tambahan (opsional)", singleLine = false)
)

fun formSesi(s: SesiLatihan) = mapOf(
    "judul" to s.judul, "tanggal" to balik(s.tanggal), "jam_mulai" to s.jamMulai.take(5),
    "jam_selesai" to s.jamSelesai.take(5), "lokasi" to s.lokasi, "catatan" to s.catatan.orEmpty()
)

fun validasiSesi(f: Map<String, String>): Map<String, String> = buildMap {
    Validasi.wajib(f["judul"].orEmpty(), "Judul")?.let { put("judul", it) }
    Validasi.tanggal(f["tanggal"].orEmpty())?.let { put("tanggal", it) }
    val mulaiErr = Validasi.jam(f["jam_mulai"].orEmpty(), "Jam mulai")
    val selesaiErr = Validasi.jam(f["jam_selesai"].orEmpty(), "Jam selesai")
    mulaiErr?.let { put("jam_mulai", it) }
    selesaiErr?.let { put("jam_selesai", it) }
    if (mulaiErr == null && selesaiErr == null) {
        val mulai = f["jam_mulai"].orEmpty().trim()
        val selesai = f["jam_selesai"].orEmpty().trim()
        if (selesai <= mulai) put("jam_selesai", "Jam selesai harus setelah jam mulai")
    }
    Validasi.wajib(f["lokasi"].orEmpty(), "Lokasi")?.let { put("lokasi", it) }
}

fun susunSesi(f: Map<String, String>) = JsonObject().apply {
    val err = validasiSesi(f)
    require(err.isEmpty()) { err.values.first() }
    addProperty("judul", f["judul"].orEmpty().trim())
    addProperty("tanggal", balik(f["tanggal"].orEmpty().trim()))
    addProperty("jam_mulai", f["jam_mulai"].orEmpty().trim())
    addProperty("jam_selesai", f["jam_selesai"].orEmpty().trim())
    addProperty("lokasi", f["lokasi"].orEmpty().trim())
    addProperty("catatan", f["catatan"].orEmpty().trim())
}

fun barisSesi(s: SesiLatihan) = listOf(
    "Judul" to s.judul, "Tanggal" to balik(s.tanggal),
    "Jam" to "${s.jamMulai.take(5)} - ${s.jamSelesai.take(5)}",
    "Lokasi" to s.lokasi, "Catatan" to s.catatan.orEmpty().ifBlank { "-" }
)

fun ringkasSesi(s: SesiLatihan) =
    s.judul to "${balik(s.tanggal)} • ${s.jamMulai.take(5)} - ${s.jamSelesai.take(5)}"

fun lencanaSesi(s: SesiLatihan): LencanaItem {
    val bagian = s.tanggal.split("-")
    val hari = bagian.getOrNull(2) ?: "--"
    val bulan = namaBulanPendek[bagian.getOrNull(1)] ?: "---"
    return LencanaItem(
        teksUtama = hari,
        teksBawah = bulan,
        lokasi = s.lokasi
    )
}

fun ikonDetailSesi(label: String): ImageVector? = when (label) {
    "Judul" -> IkonKlubKu.Kalender
    "Tanggal" -> IkonKlubKu.Kalender
    "Jam" -> IkonKlubKu.Jam
    "Lokasi" -> IkonKlubKu.Lokasi
    "Catatan" -> IkonKlubKu.Catatan
    else -> null
}

// --- Presensi ---

fun formPresensi(p: Presensi) = mapOf("status" to p.status, "keterangan" to p.keterangan.orEmpty())

fun validasiPresensi(f: Map<String, String>, baru: Boolean, pengurus: Boolean): Map<String, String> = buildMap {
    if (baru) Validasi.pilihanId(f["sesi_id"].orEmpty(), "Sesi")?.let { put("sesi_id", it) }
    if (baru && pengurus) Validasi.pilihanId(f["user_id"].orEmpty(), "Anggota")?.let { put("user_id", it) }
    val status = f["status"].orEmpty().trim()
    val daftarSah = if (pengurus) listOf("hadir", "izin", "alpa") else listOf("hadir", "izin")
    when {
        status.isEmpty() -> put("status", "Status wajib dipilih")
        status !in daftarSah -> put("status", "Status tidak valid")
    }
}

fun susunPresensi(f: Map<String, String>, baru: Boolean, pengurus: Boolean) = JsonObject().apply {
    val err = validasiPresensi(f, baru, pengurus)
    require(err.isEmpty()) { err.values.first() }
    if (baru) addProperty("sesi_id", f["sesi_id"].orEmpty().trim().toInt())
    if (baru && pengurus) addProperty("user_id", f["user_id"].orEmpty().trim().toInt())
    addProperty("status", f["status"].orEmpty().trim())
    addProperty("keterangan", f["keterangan"].orEmpty().trim())
}

fun barisPresensi(p: Presensi) = listOf(
    "Nama" to p.nama,
    "Sesi" to p.judul,
    "Status" to p.status.replaceFirstChar { it.uppercase() },
    "Check-in" to waktu(p.waktuCheckin),
    "Keterangan" to p.keterangan.orEmpty().ifBlank { "-" }
)

fun ringkasPresensi(p: Presensi) = p.nama to p.judul

fun lencanaPresensi(p: Presensi) = LencanaItem(
    teksUtama = p.nama.trim().firstOrNull()?.uppercase() ?: "P",
    statusTeks = p.status,
    isPresensi = true
)

fun ikonDetailPresensi(label: String): ImageVector? = when (label) {
    "Nama" -> IkonKlubKu.Orang
    "Sesi" -> IkonKlubKu.Kalender
    "Status" -> IkonKlubKu.Presensi
    "Check-in" -> IkonKlubKu.Jam
    "Keterangan" -> IkonKlubKu.Catatan
    else -> null
}

// --- Inventaris ---

val kolomInventaris = listOf(
    Kolom("nama", "Nama", ikon = IkonKlubKu.Inventaris, placeholder = "Contoh: Shuttlecock"),
    Kolom("kategori", "Kategori", ikon = IkonKlubKu.Catatan, placeholder = "Contoh: Konsumsi / Lapangan"),
    Kolom("jenis", "Jenis", ikon = IkonKlubKu.Info, pilihan = listOf("habis_pakai" to "Habis pakai", "tidak_habis_pakai" to "Tidak habis pakai")),
    Kolom("stok", "Stok", KeyboardType.Number, ikon = IkonKlubKu.Inventaris, placeholder = "0"),
    Kolom("jumlah_rusak", "Jumlah rusak", KeyboardType.Number, ikon = IkonKlubKu.Peringatan, placeholder = "0"),
    Kolom("keterangan", "Keterangan", ikon = IkonKlubKu.Catatan, placeholder = "Opsional", singleLine = false)
)

fun formInventaris(i: Inventaris) = mapOf(
    "nama" to i.nama, "kategori" to i.kategori, "jenis" to i.jenis,
    "stok" to i.stok.toString(), "jumlah_rusak" to i.jumlahRusak.toString(), "keterangan" to i.keterangan.orEmpty()
)

fun validasiInventaris(f: Map<String, String>): Map<String, String> = buildMap {
    Validasi.wajib(f["nama"].orEmpty(), "Nama")?.let { put("nama", it) }
    Validasi.wajib(f["kategori"].orEmpty(), "Kategori")?.let { put("kategori", it) }
    val jenis = f["jenis"].orEmpty().trim()
    when {
        jenis.isEmpty() -> put("jenis", "Jenis wajib dipilih")
        jenis !in listOf("habis_pakai", "tidak_habis_pakai") -> put("jenis", "Jenis tidak valid")
    }
    Validasi.bilanganBulat(f["stok"].orEmpty(), "Stok", positif = false)?.let { put("stok", it) }
    Validasi.bilanganBulat(f["jumlah_rusak"].orEmpty(), "Jumlah rusak", positif = false)?.let { put("jumlah_rusak", it) }
}

fun susunInventaris(f: Map<String, String>) = JsonObject().apply {
    val err = validasiInventaris(f)
    require(err.isEmpty()) { err.values.first() }
    addProperty("nama", f["nama"].orEmpty().trim())
    addProperty("kategori", f["kategori"].orEmpty().trim())
    addProperty("jenis", f["jenis"].orEmpty().trim())
    addProperty("stok", f["stok"].orEmpty().trim().toInt())
    addProperty("jumlah_rusak", f["jumlah_rusak"].orEmpty().trim().toInt())
    addProperty("keterangan", f["keterangan"].orEmpty().trim())
}

fun barisInventaris(i: Inventaris) = listOf(
    "Nama" to i.nama,
    "Kategori" to i.kategori,
    "Jenis" to if (i.jenis == "habis_pakai") "Habis pakai" else "Tidak habis pakai",
    "Stok" to i.stok.toString(),
    "Jumlah rusak" to i.jumlahRusak.toString(),
    "Keterangan" to i.keterangan.orEmpty().ifBlank { "-" }
)

fun ringkasInventaris(i: Inventaris) = i.nama to "${i.kategori} • ${if (i.jenis == "habis_pakai") "Habis pakai" else "Aset"}"

fun lencanaInventaris(i: Inventaris) = LencanaItem(
    teksUtama = i.stok.toString(),
    teksBawah = "STOK",
    statusTeks = if (i.jumlahRusak > 0) "Rusak ${i.jumlahRusak}" else null,
    statusAktif = i.stok > 0
)

fun ikonDetailInventaris(label: String): ImageVector? = when (label) {
    "Nama" -> IkonKlubKu.Inventaris
    "Kategori" -> IkonKlubKu.Catatan
    "Jenis" -> IkonKlubKu.Info
    "Stok" -> IkonKlubKu.Inventaris
    "Jumlah rusak" -> IkonKlubKu.Peringatan
    "Keterangan" -> IkonKlubKu.Catatan
    else -> null
}

// --- Pemakaian Inventaris ---

fun formPemakaian(p: Pemakaian) = mapOf(
    "sesi_id" to p.sesiId.toString(), "inventaris_id" to p.inventarisId.toString(),
    "jumlah" to p.jumlah.toString(), "catatan" to p.catatan.orEmpty()
)

fun validasiPemakaian(f: Map<String, String>): Map<String, String> = buildMap {
    Validasi.pilihanId(f["sesi_id"].orEmpty(), "Sesi")?.let { put("sesi_id", it) }
    Validasi.pilihanId(f["inventaris_id"].orEmpty(), "Barang habis pakai")?.let { put("inventaris_id", it) }
    Validasi.bilanganBulat(f["jumlah"].orEmpty(), "Jumlah", positif = true)?.let { put("jumlah", it) }
}

fun susunPemakaian(f: Map<String, String>) = JsonObject().apply {
    val err = validasiPemakaian(f)
    require(err.isEmpty()) { err.values.first() }
    addProperty("sesi_id", f["sesi_id"].orEmpty().trim().toInt())
    addProperty("inventaris_id", f["inventaris_id"].orEmpty().trim().toInt())
    addProperty("jumlah", f["jumlah"].orEmpty().trim().toInt())
    addProperty("catatan", f["catatan"].orEmpty().trim())
}

fun barisPemakaian(p: Pemakaian) = listOf(
    "Barang" to p.namaInventaris, "Sesi" to p.judulSesi,
    "Jumlah" to p.jumlah.toString(), "Catatan" to p.catatan.orEmpty().ifBlank { "-" }
)

fun ringkasPemakaian(p: Pemakaian) = p.namaInventaris to p.judulSesi

fun lencanaPemakaian(p: Pemakaian) = LencanaItem(
    teksUtama = p.jumlah.toString(),
    teksBawah = "PAKAI"
)

fun ikonDetailPemakaian(label: String): ImageVector? = when (label) {
    "Barang" -> IkonKlubKu.Inventaris
    "Sesi" -> IkonKlubKu.Kalender
    "Jumlah" -> IkonKlubKu.Pemakaian
    "Catatan" -> IkonKlubKu.Catatan
    else -> null
}
