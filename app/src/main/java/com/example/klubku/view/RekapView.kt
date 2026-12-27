package com.example.klubku.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.klubku.viewmodel.RekapViewModel

private data class BarisRekap(
    val nama: String,
    val status: String,
    val waktuCheckin: String,
    val keterangan: String
)

private fun parseBarisCsv(baris: String): List<String> {
    val hasil = mutableListOf<String>()
    val sb = StringBuilder()
    var dalamKutip = false
    var i = 0
    while (i < baris.length) {
        val c = baris[i]
        when {
            c == '"' && dalamKutip && i + 1 < baris.length && baris[i + 1] == '"' -> {
                sb.append('"')
                i++
            }
            c == '"' -> dalamKutip = !dalamKutip
            c == ',' && !dalamKutip -> {
                hasil += sb.toString()
                sb.clear()
            }
            else -> sb.append(c)
        }
        i++
    }
    hasil += sb.toString()
    return hasil
}

private fun parseRekapCsv(isi: String): List<BarisRekap> {
    val lines = isi.lines().filter { it.isNotBlank() }
    if (lines.size <= 1) return emptyList()
    return lines.drop(1).map { line ->
        val cols = parseBarisCsv(line)
        BarisRekap(
            nama = cols.getOrElse(0) { "-" },
            status = cols.getOrElse(1) { "-" },
            waktuCheckin = cols.getOrElse(2) { "" },
            keterangan = cols.getOrElse(3) { "" }
        )
    }
}

private fun formatNamaFile(nama: String): Pair<String, String?> {
    val tanpaExt = nama.removeSuffix(".csv")
    val match = Regex("""^(.+)_(\d{2}-\d{2}-\d{4})$""").find(tanpaExt)
    return if (match != null) {
        match.groupValues[1].replace('_', ' ').trim() to match.groupValues[2]
    } else {
        tanpaExt.replace('_', ' ').trim() to null
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DaftarRekapView(
    vm: RekapViewModel,
    onBuka: (String) -> Unit,
    onKembali: () -> Unit
) {
    val s by vm.state.collectAsState()
    val warna = MaterialTheme.colorScheme
    val focus = LocalFocusManager.current
    LaunchedEffect(Unit) { vm.muatDaftar() }

    val daftarTersaring = remember(s.daftar, s.q) {
        val kata = s.q.trim().lowercase()
        if (kata.isEmpty()) s.daftar
        else s.daftar.filter { nama ->
            val (judul, tanggal) = formatNamaFile(nama)
            nama.lowercase().contains(kata) ||
                judul.lowercase().contains(kata) ||
                tanggal.orEmpty().contains(kata)
        }
    }

    val subjudul = when {
        s.loading -> "Memuat daftar rekap..."
        s.pesan != null -> null
        else -> "${daftarTersaring.size} file CSV"
    }

    Scaffold(
        containerColor = warna.background,
        topBar = {
            Surface(color = warna.surfaceContainerLowest) {
                Column {
                    TopAppBar(
                        title = {
                            Column {
                                Text(
                                    text = "Rekap Tersimpan",
                                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (!subjudul.isNullOrBlank()) {
                                    Text(
                                        text = subjudul,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = warna.onSurfaceVariant,
                                        maxLines = 1
                                    )
                                }
                            }
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = onKembali,
                                modifier = Modifier.padding(start = 4.dp)
                            ) {
                                Icon(IkonKlubKu.Kembali, contentDescription = "Kembali")
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = warna.surfaceContainerLowest,
                            titleContentColor = warna.onSurface,
                            navigationIconContentColor = warna.onSurface
                        )
                    )

                    // Pinned Search Bar (sesuai SRS 4.1)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
                    ) {
                        OutlinedTextField(
                            value = s.q,
                            onValueChange = vm::cari,
                            placeholder = {
                                Text(
                                    "Cari judul atau tanggal rekap",
                                    color = warna.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = IkonKlubKu.Cari,
                                    contentDescription = "Cari",
                                    modifier = Modifier.size(20.dp)
                                )
                            },
                            trailingIcon = if (s.q.isNotEmpty()) {
                                {
                                    IconButton(onClick = { vm.cari("") }) {
                                        Icon(
                                            imageVector = IkonKlubKu.Tutup,
                                            contentDescription = "Hapus pencarian",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            } else null,
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { focus.clearFocus() }),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = warna.surfaceContainerLowest,
                                unfocusedContainerColor = warna.surfaceContainerLow.copy(alpha = 0.7f),
                                focusedBorderColor = warna.primary,
                                unfocusedBorderColor = warna.outlineVariant.copy(alpha = 0.55f),
                                focusedLeadingIconColor = warna.primary,
                                unfocusedLeadingIconColor = warna.onSurfaceVariant
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    if (s.loading) {
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    } else {
                        HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.45f), thickness = 1.dp)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            s.pesan?.let { pesan ->
                item(key = "error") {
                    KartuPesan(
                        pesan = pesan,
                        jenis = JenisPesan.Error,
                        aksiLabel = "Coba lagi",
                        onAksi = vm::muatDaftar
                    )
                }
            }

            if (!s.loading && s.pesan == null && daftarTersaring.isEmpty()) {
                item(key = "kosong") {
                    if (s.q.isBlank()) {
                        KartuKosong(
                            judul = "Belum ada file rekap",
                            keterangan = "Buka detail Sesi Latihan lalu tekan Ekspor Rekap untuk menyimpan presensi ke file CSV lokal.",
                            ikon = IkonKlubKu.Rekap
                        )
                    } else {
                        KartuKosong(
                            judul = "File rekap tidak ditemukan",
                            keterangan = "Tidak ada hasil untuk kata kunci \"${s.q}\". Coba kata kunci lain.",
                            ikon = IkonKlubKu.Cari
                        )
                    }
                }
            }

            items(daftarTersaring) { nama ->
                val (judul, tanggal) = formatNamaFile(nama)
                Surface(
                    onClick = { onBuka(nama) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
                    shadowElevation = 0.5.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(warna.primaryContainer.copy(alpha = 0.7f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = IkonKlubKu.Rekap,
                                contentDescription = null,
                                tint = warna.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            Text(
                                text = judul,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = warna.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (tanggal != null) "Tanggal $tanggal • CSV" else nama,
                                style = MaterialTheme.typography.bodySmall,
                                color = warna.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }

                        Icon(
                            imageVector = IkonKlubKu.PanahKanan,
                            contentDescription = null,
                            tint = warna.onSurfaceVariant.copy(alpha = 0.55f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun IsiRekapView(
    nama: String,
    vm: RekapViewModel,
    onKembali: () -> Unit
) {
    val s by vm.state.collectAsState()
    val warna = MaterialTheme.colorScheme
    var tampilCsvMentah by remember { mutableStateOf(false) }
    val (judulCantik, tanggal) = remember(nama) { formatNamaFile(nama) }
    val barisList = remember(s.isi) { parseRekapCsv(s.isi) }

    LaunchedEffect(nama) { vm.baca(nama) }

    Halaman(
        judul = judulCantik.ifBlank { nama },
        subjudul = tanggal?.let { "Rekap $it" } ?: nama,
        onKembali = onKembali
    ) {
        if (s.loading) {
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
                        text = "Membaca file rekap...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = warna.onSurfaceVariant
                    )
                }
            }
        }

        s.pesan?.let {
            KartuPesan(
                pesan = it,
                jenis = JenisPesan.Error,
                aksiLabel = "Coba lagi",
                onAksi = { vm.baca(nama) }
            )
        }

        if (!s.loading && s.isi.isNotBlank()) {
            // Mode Switch Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LabelStatus(
                    teks = "${barisList.size} catatan",
                    latar = warna.primaryContainer.copy(alpha = 0.7f),
                    warnaTeks = warna.onPrimaryContainer
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !tampilCsvMentah,
                        onClick = { tampilCsvMentah = false },
                        label = { Text("Kartu") }
                    )
                    FilterChip(
                        selected = tampilCsvMentah,
                        onClick = { tampilCsvMentah = true },
                        label = { Text("CSV") }
                    )
                }
            }

            if (tampilCsvMentah) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = s.isi,
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                        color = warna.onSurface,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) {
                        barisList.forEachIndexed { idx, row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                AvatarInisial(
                                    inisial = row.nama.trim().firstOrNull()?.uppercase() ?: "A",
                                    size = 40.dp
                                )
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = row.nama,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = warna.onSurface
                                    )
                                    val infoWaktu = row.waktuCheckin.takeIf { it.isNotBlank() }?.let { iso ->
                                        val tgl = iso.take(10).split("-").reversed().joinToString("-")
                                        if (iso.length >= 16) "$tgl ${iso.substring(11, 16)}" else tgl
                                    }
                                    if (infoWaktu != null) {
                                        Text(
                                            text = "Check-in: $infoWaktu",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = warna.onSurfaceVariant
                                        )
                                    }
                                    if (row.keterangan.isNotBlank()) {
                                        Text(
                                            text = row.keterangan,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = warna.onSurfaceVariant
                                        )
                                    }
                                }
                                PillStatusPresensi(status = row.status)
                            }
                            if (idx < barisList.lastIndex) {
                                HorizontalDivider(
                                    color = warna.outlineVariant.copy(alpha = 0.4f),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
