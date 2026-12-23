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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.klubku.ui.theme.*
import com.example.klubku.viewmodel.PenyediaViewModel
import com.example.klubku.viewmodel.ProfilViewModel

private data class ItemMenu(
    val nama: String,
    val keterangan: String,
    val ikon: ImageVector,
    val warnaAksen: Color
)

@Composable
fun BerandaView(
    role: String,
    onMenu: (String) -> Unit,
    onProfil: () -> Unit,
    onLogout: () -> Unit
) {
    val warna = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()
    val isPengurus = role == "pengurus"
    val labelRole = role.replaceFirstChar { it.uppercase() }

    val menu = if (isPengurus) {
        listOf(
            ItemMenu("Anggota", "Kelola data anggota", IkonKlubKu.Anggota, if (isDark) EmeraldDarkPrimary else EmeraldPrimary),
            ItemMenu("Sesi Latihan", "Jadwal & lokasi", IkonKlubKu.Kalender, if (isDark) SlateDarkSecondary else SlateSecondary),
            ItemMenu("Presensi", "Kehadiran tiap sesi", IkonKlubKu.Presensi, if (isDark) SuccessGreenDark else SuccessGreen),
            ItemMenu("Inventaris", "Perlengkapan & stok", IkonKlubKu.Inventaris, if (isDark) AmberDarkTertiary else ModuleOrange),
            ItemMenu("Pemakaian", "Barang habis pakai", IkonKlubKu.Pemakaian, if (isDark) Color(0xFFA5B4FC) else ModuleIndigo),
            ItemMenu("Rekap Tersimpan", "File CSV lokal", IkonKlubKu.Rekap, if (isDark) Color(0xFFC4B5FD) else ModuleViolet)
        )
    } else {
        listOf(
            ItemMenu("Sesi Latihan", "Lihat & cari jadwal latihan klub", IkonKlubKu.Kalender, if (isDark) EmeraldDarkPrimary else EmeraldPrimary),
            ItemMenu("Presensi", "Check-in & riwayat", IkonKlubKu.Presensi, if (isDark) SuccessGreenDark else SuccessGreen),
            ItemMenu("Inventaris", "Daftar perlengkapan", IkonKlubKu.Inventaris, if (isDark) AmberDarkTertiary else ModuleOrange)
        )
    }

    Halaman(
        judul = "KlubKu",
        subjudul = "Ruang Kerja $labelRole",
        topBarMinimal = false,
        actions = {
            IconButton(onClick = onProfil) {
                Icon(IkonKlubKu.Orang, contentDescription = "Profil")
            }
        }
    ) {
        // Hero Profile Card
        Surface(
            onClick = onProfil,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            color = Color.Transparent,
            shadowElevation = 2.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            if (isDark) listOf(EmeraldPrimaryBright, SlateDarkContainer)
                            else listOf(EmeraldPrimary, SlateSecondary)
                        )
                    )
            ) {
                Box(
                    modifier = Modifier
                        .size(136.dp)
                        .align(Alignment.TopEnd)
                        .offset(x = 38.dp, y = (-38).dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.08f))
                )
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .align(Alignment.BottomEnd)
                        .offset(x = (-16).dp, y = 32.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.06f))
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.18f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPengurus) IkonKlubKu.Perisai else IkonKlubKu.Orang,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(27.dp)
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        LabelStatus(
                            teks = labelRole.uppercase(),
                            latar = Color.White.copy(alpha = 0.22f),
                            warnaTeks = Color.White
                        )
                        Text(
                            text = "Halo, $labelRole!",
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = Color.White
                        )
                        Text(
                            text = "Ketuk untuk melihat profil Anda",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.86f)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = IkonKlubKu.PanahKanan,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // Section Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Menu Utama",
                style = MaterialTheme.typography.titleMedium,
                color = warna.onSurface
            )
            LabelStatus(
                teks = "${menu.size} modul",
                latar = warna.primaryContainer.copy(alpha = 0.75f),
                warnaTeks = warna.onPrimaryContainer
            )
        }

        // Balanced Grid per role
        if (!isPengurus && menu.size == 3) {
            KartuMenuUtamaLebar(
                item = menu[0],
                onClick = { onMenu(menu[0].nama) }
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                KartuMenuAktif(
                    item = menu[1],
                    onClick = { onMenu(menu[1].nama) },
                    modifier = Modifier.weight(1f)
                )
                KartuMenuAktif(
                    item = menu[2],
                    onClick = { onMenu(menu[2].nama) },
                    modifier = Modifier.weight(1f)
                )
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                menu.chunked(2).forEach { baris ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        baris.forEach { item ->
                            KartuMenuAktif(
                                item = item,
                                onClick = { onMenu(item.nama) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (baris.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(Modifier.height(4.dp))

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, warna.error.copy(alpha = 0.38f)),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = warna.error)
        ) {
            Icon(
                imageVector = IkonKlubKu.Keluar,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Logout", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun KartuMenuAktif(
    item: ItemMenu,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val warna = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier.heightIn(min = 128.dp),
        shape = RoundedCornerShape(20.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .background(item.warnaAksen.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = item.ikon,
                        contentDescription = null,
                        tint = item.warnaAksen,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(warna.surfaceContainerLow),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = IkonKlubKu.PanahKanan,
                        contentDescription = null,
                        tint = warna.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = item.nama,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = warna.onSurface
                )
                Text(
                    text = item.keterangan,
                    style = MaterialTheme.typography.bodySmall,
                    color = warna.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun KartuMenuUtamaLebar(
    item: ItemMenu,
    onClick: () -> Unit
) {
    val warna = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, item.warnaAksen.copy(alpha = 0.25f)),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(item.warnaAksen.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.ikon,
                    contentDescription = null,
                    tint = item.warnaAksen,
                    modifier = Modifier.size(26.dp)
                )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = item.nama,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = warna.onSurface
                )
                Text(
                    text = item.keterangan,
                    style = MaterialTheme.typography.bodySmall,
                    color = warna.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(warna.primaryContainer.copy(alpha = 0.65f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = IkonKlubKu.PanahKanan,
                    contentDescription = null,
                    tint = warna.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun ProfilView(
    onKembali: () -> Unit,
    vm: ProfilViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val s by vm.state.collectAsState()
    val warna = MaterialTheme.colorScheme
    LaunchedEffect(Unit) { vm.muat() }

    Halaman("Profil", onKembali = onKembali) {
        val u = s.user
        when {
            u != null -> {
                val initial = u.nama.trim().firstOrNull()?.uppercase() ?: "K"
                val roleLabel = u.role.replaceFirstChar { it.uppercase() }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
                    shadowElevation = 1.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AvatarInisial(inisial = initial, size = 78.dp, gradien = true)
                        Text(
                            text = u.nama,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = warna.onSurface
                        )
                        LabelStatus(
                            teks = roleLabel,
                            latar = warna.primaryContainer,
                            warnaTeks = warna.onPrimaryContainer
                        )
                    }
                }

                Text(
                    text = "Informasi Akun",
                    style = MaterialTheme.typography.titleSmall,
                    color = warna.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 4.dp)) {
                        BarisInfo("Email", u.email, IkonKlubKu.Email)
                        BarisInfo("Peran", roleLabel, IkonKlubKu.Perisai)
                        BarisInfo("Angkatan", u.angkatan, IkonKlubKu.Angkatan)
                        BarisInfo("No. HP", u.noHp, IkonKlubKu.Telepon, tampilDivider = false)
                    }
                }
            }

            s.pesan != null -> {
                KartuPesan(pesan = s.pesan!!, jenis = JenisPesan.Error)
                TombolUtama(
                    teks = "Coba lagi",
                    onClick = vm::muat,
                    ikon = IkonKlubKu.Segar
                )
            }

            else -> {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator()
                        Text(
                            text = "Memuat profil...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = warna.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
