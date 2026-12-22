package com.example.klubku.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.klubku.ui.theme.*
import com.example.klubku.viewmodel.AuthViewModel
import com.example.klubku.viewmodel.PenyediaViewModel
import com.example.klubku.viewmodel.Validasi

@Composable
fun LoginView(
    onRegister: () -> Unit,
    vm: AuthViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s by vm.state.collectAsState()
    val focus = LocalFocusManager.current
    val warna = MaterialTheme.colorScheme

    Halaman(judul = "Login KlubKu", topBarMinimal = true) {
        // Airy Centered Brand Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(88.dp)
                        .clip(CircleShape)
                        .background(warna.primaryContainer.copy(alpha = 0.5f))
                )
                KlubKuLogo(size = 66.dp)
            }

            Text(
                text = "KlubKu",
                style = MaterialTheme.typography.displayMedium,
                color = warna.onBackground
            )
            Text(
                text = "Kelola jadwal latihan, presensi anggota, dan inventaris klub olahraga dalam satu aplikasi.",
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 2.dp)
            ) {
                listOf("Jadwal", "Presensi", "Inventaris").forEach { tag ->
                    LabelStatus(
                        teks = tag,
                        latar = warna.primaryContainer.copy(alpha = 0.6f),
                        warnaTeks = warna.onPrimaryContainer
                    )
                }
            }
        }

        // Single Clean Elevated Form Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = warna.surfaceContainerLowest,
            border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Masuk ke Akun",
                    style = MaterialTheme.typography.titleLarge,
                    color = warna.onSurface
                )

                BidangTeks(
                    label = "Email",
                    nilai = s.form.email,
                    ubah = { vm.ubahLogin(s.form.copy(email = it)) },
                    tipe = KeyboardType.Email,
                    ikon = IkonKlubKu.Email,
                    placeholder = "nama@klubku.id",
                    errorText = s.fieldErrors["email"],
                    imeAction = ImeAction.Next
                )

                BidangTeks(
                    label = "Password",
                    nilai = s.form.password,
                    ubah = { vm.ubahLogin(s.form.copy(password = it)) },
                    tipe = KeyboardType.Password,
                    ikon = IkonKlubKu.Kunci,
                    placeholder = "Masukkan password",
                    errorText = s.fieldErrors["password"],
                    imeAction = ImeAction.Done,
                    onDone = {
                        focus.clearFocus()
                        vm.login()
                    }
                )

                s.pesan?.let {
                    KartuPesan(pesan = it, jenis = JenisPesan.Error)
                }

                Spacer(Modifier.height(2.dp))

                TombolUtama(
                    teks = "Login",
                    onClick = {
                        focus.clearFocus()
                        vm.login()
                    },
                    loading = s.loading,
                    teksLoading = "Memverifikasi..."
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Belum punya akun?",
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant
            )
            TextButton(onClick = onRegister) {
                Text(
                    text = "Daftar sekarang",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = warna.primary
                )
            }
        }
    }
}

@Composable
private fun HeaderBagianForm(
    judul: String,
    jumlahError: Int,
    lengkapValid: Boolean
) {
    val warna = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = judul,
            style = MaterialTheme.typography.labelLarge,
            color = warna.primary
        )
        when {
            jumlahError > 0 -> LabelStatus(
                teks = "$jumlahError perlu diperbaiki",
                latar = warna.errorContainer,
                warnaTeks = warna.onErrorContainer
            )
            lengkapValid -> LabelStatus(
                teks = "Lengkap",
                latar = if (isDark) SuccessContainerDark else SuccessContainerLight,
                warnaTeks = if (isDark) SuccessGreenDark else SuccessGreen
            )
        }
    }
}

@Composable
fun RegisterView(
    onKembali: () -> Unit,
    vm: AuthViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s by vm.state.collectAsState()
    val focus = LocalFocusManager.current
    val warna = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()
    val isSukses = s.pesan?.contains("dibuat", ignoreCase = true) == true

    val errorDataDiri = listOf("nama", "angkatan", "no_hp").count { s.fieldErrors.containsKey(it) }
    val validDataDiri = Validasi.nama(s.form.nama) == null &&
        Validasi.angkatan(s.form.angkatan) == null &&
        Validasi.noHp(s.form.noHp) == null

    val errorKeamanan = listOf("email", "password").count { s.fieldErrors.containsKey(it) }
    val validKeamanan = Validasi.email(s.form.email) == null &&
        Validasi.password(s.form.password, wajib = true) == null

    Halaman(
        judul = "Daftar Anggota",
        subjudul = "Akun baru otomatis berperan Anggota",
        onKembali = onKembali,
        topBarMinimal = false,
        bottomBar = {
            BarAksiBawah {
                TombolUtama(
                    teks = "Daftar",
                    onClick = {
                        focus.clearFocus()
                        vm.register()
                    },
                    loading = s.loading,
                    teksLoading = "Mendaftarkan..."
                )
            }
        }
    ) {
        s.pesan?.let { pesan ->
            if (isSukses) {
                KartuPesan(
                    pesan = pesan,
                    jenis = JenisPesan.Sukses,
                    aksiLabel = "Login",
                    onAksi = onKembali
                )
            } else {
                KartuPesan(pesan = pesan, jenis = JenisPesan.Error)
            }
        }

        // Grouped Form Card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = warna.surfaceContainerLowest,
            border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
            shadowElevation = 1.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HeaderBagianForm(
                    judul = "Data Diri",
                    jumlahError = errorDataDiri,
                    lengkapValid = validDataDiri
                )

                BidangTeks(
                    label = "Nama",
                    nilai = s.form.nama,
                    ubah = { vm.ubah(s.form.copy(nama = Validasi.filterNama(it))) },
                    ikon = IkonKlubKu.Orang,
                    placeholder = "Nama lengkap (huruf saja)",
                    errorText = s.fieldErrors["nama"]
                )
                BidangTeks(
                    label = "Angkatan",
                    nilai = s.form.angkatan,
                    ubah = { vm.ubah(s.form.copy(angkatan = it)) },
                    tipe = KeyboardType.Number,
                    ikon = IkonKlubKu.Angkatan,
                    placeholder = "Contoh: 2024",
                    bantuan = "Tahun angkatan 4 digit",
                    errorText = s.fieldErrors["angkatan"]
                )
                BidangTeks(
                    label = "No. HP",
                    nilai = s.form.noHp,
                    ubah = { vm.ubah(s.form.copy(noHp = it)) },
                    tipe = KeyboardType.Phone,
                    ikon = IkonKlubKu.Telepon,
                    placeholder = "08xxxxxxxxxx",
                    bantuan = "Diawali 08 atau +628 (10–15 digit)",
                    errorText = s.fieldErrors["no_hp"]
                )

                HorizontalDivider(
                    color = warna.outlineVariant.copy(alpha = 0.45f),
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                HeaderBagianForm(
                    judul = "Keamanan Akun",
                    jumlahError = errorKeamanan,
                    lengkapValid = validKeamanan
                )

                BidangTeks(
                    label = "Email",
                    nilai = s.form.email,
                    ubah = { vm.ubah(s.form.copy(email = it)) },
                    tipe = KeyboardType.Email,
                    ikon = IkonKlubKu.Email,
                    placeholder = "nama@klubku.id",
                    errorText = s.fieldErrors["email"]
                )
                BidangTeks(
                    label = "Password",
                    nilai = s.form.password,
                    ubah = { vm.ubah(s.form.copy(password = it)) },
                    tipe = KeyboardType.Password,
                    ikon = IkonKlubKu.Kunci,
                    placeholder = "Buat password akun",
                    bantuan = if (s.form.password.isEmpty()) "Minimal 8 karakter, tanpa spasi di awal/akhir" else null,
                    errorText = s.fieldErrors["password"],
                    imeAction = ImeAction.Done,
                    onDone = {
                        focus.clearFocus()
                        vm.register()
                    }
                )

                // Live Password Checklist
                if (s.form.password.isNotEmpty()) {
                    val cukupPanjang = s.form.password.length >= 8
                    val tanpaSpasiTepi = s.form.password == s.form.password.trim() && s.form.password.isNotBlank()
                    val okBg = if (isDark) SuccessContainerDark else SuccessContainerLight
                    val okFg = if (isDark) SuccessGreenDark else SuccessGreen
                    val warnBg = if (isDark) WarningContainerDark else WarningContainerLight
                    val warnFg = if (isDark) WarningAmberDark else WarningAmber

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        LabelStatus(
                            teks = if (cukupPanjang) "8+ karakter" else "${s.form.password.length}/8 karakter",
                            latar = if (cukupPanjang) okBg else warnBg,
                            warnaTeks = if (cukupPanjang) okFg else warnFg
                        )
                        if (!tanpaSpasiTepi) {
                            LabelStatus(
                                teks = "Tanpa spasi tepi",
                                latar = warna.errorContainer,
                                warnaTeks = warna.onErrorContainer
                            )
                        }
                    }
                }
            }
        }
    }
}
