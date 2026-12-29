# KlubKu – Aplikasi Manajemen Latihan, Presensi, dan Inventaris Klub Olahraga

Tugas Project Akhir Mata Kuliah **Pengembangan Aplikasi Mobile (PAM) 2026**
Program Studi Teknologi Informasi – Universitas Muhammadiyah Yogyakarta

| | |
|---|---|
| **Nama** | Muhammad Riswanda Putra Nugraha |
| **NIM** | 20240140021 |
| **Tema** | Manajemen Klub Olahraga |
| **Dosen Pengampu** | Haris Setyawan, S.T., M.Eng. |
| **Instruktur** | Pascal Pahlevi Pasha |
| **Asisten** | Gibran Fathoni Belva |

---

## 📌 Deskripsi Singkat

**KlubKu** adalah aplikasi Android untuk menggantikan pencatatan manual jadwal latihan, presensi anggota, dan perlengkapan klub olahraga. KlubKu mencatat data anggota, sesi latihan, presensi (check-in dan rekap), inventaris, transaksi pemakaian inventaris (dengan pengurangan stok otomatis), serta ekspor dan pembacaan ulang rekap CSV di penyimpanan lokal.

Aplikasi memiliki dua peran pengguna:
- **Pengurus** – pengelola utama. Dapat melakukan CRUDS anggota, sesi latihan, presensi seluruh anggota, inventaris, pemakaian inventaris (pengurangan stok otomatis), serta ekspor/baca rekap CSV.
- **Anggota** – anggota klub. Dapat melihat profil, daftar/detail sesi dan inventaris, serta melakukan check-in dan melihat riwayat presensi sendiri.

---

## 📄 Dokumen SRS

Dokumen *Software Requirement Specification* (SRS) menjadi acuan pengembangan aplikasi ini.

| Dokumen | Versi | File |
|---|---|---|
| SRS KlubKu (terbaru) | 0.3 | `SRS_KlubKu_v0.3.docx` |

**Riwayat revisi SRS:**

| Versi | Tanggal | Keterangan |
|---|---|---|
| 0.1 | 11/29/2026 | Draft awal SRS KlubKu |
| 0.2 | 11/29/2026 | Pembaruan library, penyimpanan token, repo API, dan program studi |
| 0.3 | 11/29/2026 | Perbaikan hak akses, presensi, inventaris, dan penambahan diagram |

---

## 🛠️ Teknologi

| Bagian | Teknologi |
|---|---|
| Aplikasi Mobile | Kotlin 2.2.10, Jetpack Compose (BOM 2026.02.01), Material 3 |
| Arsitektur | MVVM (`ViewModel` + `StateFlow` + `Repository`) |
| Navigasi | Navigation Compose 2.10.2 |
| Koneksi API | Retrofit 2.11.0 + OkHttp 4.12.0 |
| Penyimpanan Lokal | DataStore Preferences 1.1.1 (token & peran), Internal Storage `filesDir` (CSV rekap) |
| Backend | Node.js + Express.js (`0021_API_KlubKu`) |
| Database | MySQL |
| Tools | Android Studio, Visual Studio Code, GitHub |

---

## ✅ Status Fitur

Keterangan: ⬜ Belum · 🔄 Dikerjakan · ✅ Selesai

| No | Fitur | Peran | Status |
|---|---|---|---|
| F1 | Autentikasi (register, login, refresh token, logout) | Semua | ✅ Selesai |
| F2 | Otorisasi berbasis peran (Pengurus & Anggota) | Semua | ✅ Selesai |
| F3 | Manajemen Anggota (CRUDS) | Pengurus | ✅ Selesai |
| F4 | Manajemen Sesi Latihan (CRUDS) | Semua (lihat/cari), Pengurus (CRUDS) | ✅ Selesai |
| F5 | Presensi (check-in & CRUDS) | Anggota (milik sendiri), Pengurus (semua) | ✅ Selesai |
| F6 | Manajemen Inventaris (CRUDS) | Semua (lihat/cari), Pengurus (CRUDS) | ✅ Selesai |
| F7 | Pemakaian Inventaris (CRUDS + transaksi stok) | Pengurus | ✅ Selesai |
| F8 | Ekspor & Baca Rekap Presensi (CSV di `filesDir`) | Pengurus | ✅ Selesai |

---

## 🗓️ Timeline Project

| Tahap | Periode | Status |
|---|---|---|
| Inisialisasi Repo & Tema | 30 Nov – 6 Des 2026 | ✅ Selesai |
| Autentikasi, Model Data & API Client | 7 – 13 Des 2026 | ✅ Selesai |
| Repositori, DI, ViewModel & Navigasi | 14 – 20 Des 2026 | ✅ Selesai |
| Layar Utama, CRUDS & Rekap CSV | 21 – 28 Des 2026 | ✅ Selesai |

---

## 📅 Progress Mingguan

### Minggu 1 (30 Nov – 6 Des 2026) – Inisialisasi, Tema & Entry Point
- ✅ Inisialisasi repositori `0021_KlubKu`, `.gitignore`, dan kerangka `README.md` (`fb9eac3`).
- ✅ Konfigurasi palet warna, tipografi, tema Material 3, ikon, `MainActivity.kt`, dan `KlubKuApp.kt`.

### Minggu 2 (7 – 13 Des 2026) – Model Data, SessionStore & API Service
- ✅ Penambahan model autentikasi (`Auth.kt`) dan domain (`Data.kt`).
- ✅ Implementasi `SessionStore.kt` (DataStore), `ApiService.kt`, `CrudService.kt`, `AuthRepositori.kt`, `AuthViewModel.kt`, dan `Validasi.kt`.

### Minggu 3 (14 – 20 Des 2026) – Repositori, ViewModel, Navigasi & Komponen
- ✅ Penambahan `CrudRepositori.kt`, `AppContainer.kt`, `Pesan.kt`, `ProfilViewModel.kt`, `CrudViewModel.kt`, dan `PenyediaViewModel.kt`.
- ✅ Definisi `Route.kt`, `Navigasi.kt`, `Komponen.kt`, dan `Modul.kt` (`3f0f775`).

### Minggu 4 (21 – 26 Des 2026) – Layar Utama, CRUDS & Rekap State
- ✅ Implementasi `AuthView.kt` (`e7440a3`), `BerandaView.kt` (`8b7a22f`), dan `CrudView.kt` (`85f0f74`).
- ✅ Penambahan `RekapRepositori.kt` dan `RekapViewModel.kt` (`b43aad9`).

### Minggu 5 (27 – 28 Des 2026) – Ekspor & Baca Rekap CSV
- ✅ Implementasi `RekapView.kt` untuk ekspor dan baca rekap presensi CSV di `filesDir` (`2854045`).

---

## 📁 Struktur Repository Saat Ini

```text
0021_KlubKu/
├── app/
│   └── src/main/java/com/example/klubku/
│       ├── apiservice/
│       ├── controllNavigasi/
│       ├── modeldata/
│       ├── repositori/
│       ├── ui/theme/
│       ├── view/
│       └── viewmodel/
├── .gitignore
└── README.md
