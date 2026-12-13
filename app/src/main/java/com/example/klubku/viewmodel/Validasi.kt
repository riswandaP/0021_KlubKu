package com.example.klubku.viewmodel

import java.util.Calendar
import java.util.GregorianCalendar

/**
 * Kumpulan fungsi validasi murni Kotlin (kompatibel Android API 24+).
 * Mengembalikan pesan kesalahan Bahasa Indonesia, atau null jika valid.
 */
object Validasi {
    private val polaEmailLokal = Regex("""^[A-Za-z0-9._%+\-]+$""")
    private val polaEmailLabel = Regex("""^[A-Za-z0-9]([A-Za-z0-9\-]*[A-Za-z0-9])?$""")
    private val polaEmailTld = Regex("""^[A-Za-z]{2,}$""")
    private val polaTanggal = Regex("""^\d{2}-\d{2}-\d{4}$""")
    private val polaJam = Regex("""^([01]\d|2[0-3]):[0-5]\d$""")
    private val polaAngka = Regex("""^\d+$""")
    private val polaKarakterHp = Regex("""^\+?[\d\s\-]+$""")

    fun wajib(nilai: String, label: String): String? =
        if (nilai.trim().isEmpty()) "$label wajib diisi" else null

    fun filterNama(input: String): String =
        input.filter { it.isLetter() || it == ' ' }

    fun nama(nilai: String): String? {
        val v = nilai.trim()
        val jumlahHuruf = v.count { it.isLetter() }
        return when {
            v.isEmpty() -> "Nama wajib diisi"
            v.length > 100 -> "Nama maksimal 100 karakter"
            !v.all { it.isLetter() || it == ' ' } -> "Nama hanya boleh berisi huruf dan spasi"
            jumlahHuruf < 2 -> "Nama minimal 2 huruf"
            else -> null
        }
    }

    fun email(nilai: String): String? {
        val v = nilai.trim()
        if (v.isEmpty()) return "Email wajib diisi"
        if (v.any { it.isWhitespace() }) return "Email tidak boleh mengandung spasi"
        val parts = v.split("@")
        if (parts.size != 2) return "Format email tidak valid (contoh: nama@email.com)"
        val lokal = parts[0]
        val domain = parts[1]
        if (lokal.isEmpty() || lokal.length > 64) return "Format email tidak valid"
        if (lokal.startsWith(".") || lokal.endsWith(".") || lokal.contains("..")) {
            return "Format email tidak valid"
        }
        if (!polaEmailLokal.matches(lokal)) return "Format email tidak valid"
        if (domain.isEmpty() || !domain.contains(".") || domain.contains("..")) {
            return "Domain email tidak valid (contoh: gmail.com)"
        }
        val labels = domain.split(".")
        if (labels.any { it.isEmpty() || !polaEmailLabel.matches(it) }) {
            return "Domain email tidak valid"
        }
        if (!polaEmailTld.matches(labels.last())) return "Domain email tidak valid"
        return null
    }

    fun password(nilai: String, wajib: Boolean = true): String? = when {
        nilai.isEmpty() -> if (wajib) "Password wajib diisi" else null
        nilai.isBlank() -> "Password tidak boleh hanya spasi"
        nilai != nilai.trim() -> "Password tidak boleh diawali atau diakhiri spasi"
        nilai.length < 8 -> "Password minimal 8 karakter (saat ini ${nilai.length} karakter)"
        else -> null
    }

    fun angkatan(nilai: String): String? {
        val v = nilai.trim()
        val tahunMaks = Calendar.getInstance().get(Calendar.YEAR) + 1
        return when {
            v.isEmpty() -> "Angkatan wajib diisi"
            !polaAngka.matches(v) -> "Angkatan harus berupa angka"
            v.length != 4 -> "Masukkan tahun angkatan 4 digit (contoh: 2024)"
            v.toInt() !in 1990..tahunMaks -> "Tahun angkatan harus antara 1990–$tahunMaks"
            else -> null
        }
    }

    fun noHp(nilai: String): String? {
        val v = nilai.trim()
        if (v.isEmpty()) return "No. HP wajib diisi"
        if (!polaKarakterHp.matches(v)) return "No. HP hanya boleh berisi angka"
        val bersih = v.replace(Regex("""[\s\-]"""), "")
        val digit = bersih.count { it.isDigit() }
        if (!(bersih.startsWith("08") || bersih.startsWith("+628") || bersih.startsWith("628"))) {
            return "No. HP harus diawali 08 atau +628"
        }
        if (digit < 10 || digit > 15) return "No. HP harus terdiri dari 10–15 digit"
        return null
    }

    fun tanggal(nilai: String): String? {
        val v = nilai.trim()
        if (v.isEmpty()) return "Tanggal wajib diisi"
        if (!polaTanggal.matches(v)) return "Format tanggal harus dd-MM-yyyy"
        val bagian = v.split("-").map { it.toInt() }
        val hari = bagian[0]
        val bulan = bagian[1]
        val tahun = bagian[2]
        if (bulan !in 1..12 || tahun < 1900 || tahun > 2100) return "Tanggal tidak valid"
        return try {
            val cal = GregorianCalendar().apply {
                isLenient = false
                set(Calendar.YEAR, tahun)
                set(Calendar.MONTH, bulan - 1)
                set(Calendar.DAY_OF_MONTH, hari)
            }
            cal.time
            null
        } catch (_: Exception) {
            "Tanggal tidak ada pada kalender"
        }
    }

    fun jam(nilai: String, label: String): String? {
        val v = nilai.trim()
        return when {
            v.isEmpty() -> "$label wajib diisi"
            !polaJam.matches(v) -> "Format $label harus HH:mm (00:00–23:59)"
            else -> null
        }
    }

    fun bilanganBulat(nilai: String, label: String, positif: Boolean = false): String? {
        val v = nilai.trim()
        if (v.isEmpty()) return "$label wajib diisi"
        val n = v.toIntOrNull() ?: return "$label harus berupa angka bulat"
        if (positif && n <= 0) return "$label harus lebih dari 0"
        if (!positif && n < 0) return "$label tidak boleh negatif"
        return null
    }

    fun pilihanId(nilai: String, label: String): String? {
        val v = nilai.trim()
        if (v.isEmpty()) return "$label wajib dipilih"
        val n = v.toIntOrNull()
        if (n == null || n <= 0) return "$label tidak valid"
        return null
    }
}
