package com.example.klubku.view

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.klubku.ui.theme.*
import com.example.klubku.viewmodel.CrudState
import com.example.klubku.viewmodel.CrudViewModel
import com.google.gson.JsonObject

data class Kolom(
    val kunci: String,
    val label: String,
    val tipe: KeyboardType = KeyboardType.Text,
    val saklar: Boolean = false,
    val pilihan: List<Pair<String, String>>? = null,
    val ikon: ImageVector? = null,
    val placeholder: String? = null,
    val bantuan: String? = null,
    val singleLine: Boolean = true,
    val filterInput: ((String) -> String)? = null
)

data class LencanaItem(
    val teksUtama: String,
    val teksBawah: String? = null,
    val statusTeks: String? = null,
    val statusAktif: Boolean? = null,
    val lokasi: String? = null,
    val isPresensi: Boolean = false
)

@Composable
private fun <T> Status(s: CrudState<T>, onCobaLagi: (() -> Unit)? = null) {
    if (s.loading) {
        LinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(50))
        )
    }
    s.pesan?.let {
        KartuPesan(
            pesan = it,
            jenis = JenisPesan.Error,
            aksiLabel = if (onCobaLagi != null && s.daftar.isEmpty()) "Coba lagi" else null,
            onAksi = onCobaLagi
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> DaftarView(
    judul: String,
    petunjuk: String,
    vm: CrudViewModel<T>,
    ringkas: (T) -> Pair<String, String>,
    onBuka: (T) -> Unit,
    onTambah: (() -> Unit)?,
    onKembali: () -> Unit,
    lencana: ((T) -> LencanaItem)? = null
) {
    val s by vm.state.collectAsState()
    val warna = MaterialTheme.colorScheme
    val focus = LocalFocusManager.current
    LaunchedEffect(Unit) { vm.cari() }

    val subjudul = when {
        s.loading -> "Memuat data..."
        s.pesan != null -> null
        else -> "${s.daftar.size} data ditampilkan"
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
                                    text = judul,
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

                    // Pinned Search Bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
                    ) {
                        OutlinedTextField(
                            value = s.q,
                            onValueChange = { vm.cari(it) },
                            placeholder = { Text(petunjuk, color = warna.onSurfaceVariant.copy(alpha = 0.7f)) },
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
        },
        floatingActionButton = {
            if (onTambah != null) {
                ExtendedFloatingActionButton(
                    onClick = onTambah,
                    icon = { Icon(IkonKlubKu.Tambah, contentDescription = null) },
                    text = { Text("Tambah", style = MaterialTheme.typography.labelLarge) },
                    containerColor = warna.primary,
                    contentColor = warna.onPrimary,
                    shape = RoundedCornerShape(16.dp),
                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 3.dp)
                )
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 14.dp,
                bottom = if (onTambah != null) 96.dp else 28.dp
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            s.pesan?.let { pesan ->
                item(key = "error") {
                    KartuPesan(
                        pesan = pesan,
                        jenis = JenisPesan.Error,
                        aksiLabel = if (s.daftar.isEmpty()) "Coba lagi" else null,
                        onAksi = { vm.cari(s.q) }
                    )
                }
            }

            if (!s.loading && s.pesan == null && s.daftar.isEmpty()) {
                item(key = "kosong") {
                    KartuKosong(
                        judul = if (s.q.isBlank()) "Belum ada data" else "Data tidak ditemukan",
                        keterangan = if (s.q.isBlank()) {
                            if (onTambah != null) "Tekan tombol + Tambah untuk menambahkan data baru."
                            else "Belum ada data $judul yang tersedia saat ini."
                        } else {
                            "Tidak ada hasil untuk kata kunci \"${s.q}\". Coba kata kunci lain."
                        },
                        ikon = if (s.q.isBlank()) IkonKlubKu.Info else IkonKlubKu.Cari
                    )
                }
            }

            items(s.daftar) { x ->
                val (utama, kedua) = ringkas(x)
                val info = lencana?.invoke(x)

                Surface(
                    onClick = { onBuka(x) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = warna.surfaceContainerLowest,
                    border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
                    shadowElevation = 0.5.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (info != null) {
                            if (info.teksBawah != null) {
                                LencanaKalender(hari = info.teksUtama, bulan = info.teksBawah)
                            } else {
                                AvatarInisial(
                                    inisial = info.teksUtama,
                                    aktif = info.statusAktif != false,
                                    size = 46.dp
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = utama,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = warna.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = kedua,
                                style = MaterialTheme.typography.bodySmall,
                                color = warna.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (!info?.lokasi.isNullOrBlank()) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = IkonKlubKu.Lokasi,
                                        contentDescription = null,
                                        tint = warna.primary,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = info!!.lokasi!!,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = warna.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }

                        if (info?.statusTeks != null) {
                            when {
                                info.isPresensi -> PillStatusPresensi(status = info.statusTeks)
                                info.statusTeks.startsWith("Rusak") -> LabelStatus(
                                    teks = info.statusTeks,
                                    latar = warna.errorContainer,
                                    warnaTeks = warna.onErrorContainer
                                )
                                else -> PillStatusAktif(aktif = info.statusAktif != false)
                            }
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
fun <T> DetailView(
    judul: String,
    id: Int,
    vm: CrudViewModel<T>,
    baris: (T) -> List<Pair<String, String>>,
    onUbah: (() -> Unit)?,
    onKembali: () -> Unit,
    ikonLabel: (String) -> ImageVector? = { null },
    lencana: ((T) -> LencanaItem)? = null,
    tambahan: @Composable (T) -> Unit = {}
) {
    val s by vm.state.collectAsState()
    var konfirmasi by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val warna = MaterialTheme.colorScheme

    LaunchedEffect(id) { vm.muat(id) }
    LaunchedEffect(s.selesai) {
        if (s.selesai) {
            Toast.makeText(context, "Data dihapus", Toast.LENGTH_SHORT).show()
            onKembali()
        }
    }

    Halaman(
        judul = judul,
        onKembali = onKembali,
        bottomBar = {
            if (onUbah != null && s.item != null) {
                BarAksiBawah {
                    OutlinedButton(
                        onClick = { konfirmasi = true },
                        modifier = Modifier
                            .weight(0.4f)
                            .heightIn(min = 50.dp),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, warna.error.copy(alpha = 0.45f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = warna.error)
                    ) {
                        Icon(IkonKlubKu.Hapus, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Hapus", style = MaterialTheme.typography.labelLarge)
                    }
                    TombolUtama(
                        teks = "Ubah",
                        onClick = onUbah,
                        ikon = IkonKlubKu.Ubah,
                        modifier = Modifier.weight(0.6f)
                    )
                }
            }
        }
    ) {
        Status(s)
        s.item?.let { x ->
            val items = baris(x)
            val headline = items.firstOrNull()?.second.orEmpty()
            val detailItems = if (items.size > 1) items.drop(1) else items
            val info = lencana?.invoke(x)

            // Hero Summary Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = warna.surfaceContainerLowest,
                border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (info != null && info.teksBawah != null) {
                        LencanaKalender(hari = info.teksUtama, bulan = info.teksBawah, besar = true)
                    } else {
                        AvatarInisial(
                            inisial = info?.teksUtama ?: headline.trim().firstOrNull()?.uppercase() ?: "D",
                            aktif = info?.statusAktif != false,
                            size = 56.dp,
                            gradien = info?.statusAktif != false
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            text = headline,
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = warna.onSurface
                        )
                        when {
                            info?.isPresensi == true && info.statusTeks != null -> {
                                PillStatusPresensi(status = info.statusTeks)
                            }
                            info?.statusTeks?.startsWith("Rusak") == true -> {
                                LabelStatus(
                                    teks = info.statusTeks,
                                    latar = warna.errorContainer,
                                    warnaTeks = warna.onErrorContainer
                                )
                            }
                            info?.statusTeks != null -> {
                                PillStatusAktif(aktif = info.statusAktif != false)
                            }
                            !info?.lokasi.isNullOrBlank() -> {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = IkonKlubKu.Lokasi,
                                        contentDescription = null,
                                        tint = warna.primary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = info!!.lokasi!!,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = warna.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Text(
                text = "Informasi Lengkap",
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
                    detailItems.forEachIndexed { idx, (label, nilai) ->
                        BarisInfo(
                            label = label,
                            nilai = nilai,
                            ikon = ikonLabel(label),
                            tampilDivider = idx < detailItems.lastIndex
                        )
                    }
                }
            }

            tambahan(x)
        }
    }

    if (konfirmasi) {
        DialogHapus(
            onKonfirmasi = {
                konfirmasi = false
                vm.hapus(id)
            },
            onBatal = { konfirmasi = false }
        )
    }
}

@Composable
fun <T> FormView(
    judul: String,
    id: Int?,
    vm: CrudViewModel<T>,
    kolom: List<Kolom>,
    keForm: (T) -> Map<String, String>,
    susun: (Map<String, String>) -> JsonObject,
    onKembali: () -> Unit,
    validasi: ((Map<String, String>) -> Map<String, String>)? = null
) {
    val s by vm.state.collectAsState()
    val context = LocalContext.current
    val focus = LocalFocusManager.current
    val warna = MaterialTheme.colorScheme
    var fieldError by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    val punyaFormatWaktu = remember(kolom) { kolom.any { it.kunci == "tanggal" } }

    LaunchedEffect(id) { if (id != null && s.item == null) vm.muat(id, keForm) }
    LaunchedEffect(s.selesai) {
        if (s.selesai) {
            Toast.makeText(context, "Data disimpan", Toast.LENGTH_SHORT).show()
            onKembali()
        }
    }

    fun hapusErrorField(kunci: String) {
        if (fieldError.isEmpty()) return
        val baru = fieldError.toMutableMap()
        baru.remove(kunci)
        if (kunci == "jam_mulai" && baru["jam_selesai"] == "Jam selesai harus setelah jam mulai") {
            baru.remove("jam_selesai")
        }
        fieldError = baru
    }

    Halaman(
        judul = judul,
        onKembali = onKembali,
        bottomBar = {
            BarAksiBawah {
                TombolUtama(
                    teks = "Simpan",
                    onClick = {
                        focus.clearFocus()
                        val hasilValidasi = validasi?.invoke(s.form).orEmpty()
                        if (hasilValidasi.isNotEmpty()) {
                            fieldError = hasilValidasi
                            val ringkas = if (hasilValidasi.size == 1) {
                                hasilValidasi.values.first()
                            } else {
                                "Periksa kembali ${hasilValidasi.size} kolom yang belum sesuai"
                            }
                            vm.pesan(ringkas)
                            return@TombolUtama
                        }
                        try {
                            fieldError = emptyMap()
                            vm.simpan(id, susun(s.form))
                        } catch (e: IllegalArgumentException) {
                            vm.pesan(e.message ?: "Data tidak valid")
                        }
                    },
                    enabled = id == null || s.item != null,
                    loading = s.loading,
                    teksLoading = "Menyimpan..."
                )
            }
        }
    ) {
        if (s.loading && id != null && s.item == null) {
            LinearProgressIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(50))
            )
        }

        if (punyaFormatWaktu) {
            KartuPesan(
                pesan = "Gunakan format tanggal dd-MM-yyyy dan jam HH:mm.",
                jenis = JenisPesan.Info
            )
        }

        s.pesan?.let {
            KartuPesan(pesan = it, jenis = JenisPesan.Error)
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = warna.surfaceContainerLowest,
            border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f)),
            shadowElevation = 1.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                kolom.forEachIndexed { idx, k ->
                    val nilai = s.form[k.kunci].orEmpty()
                    when {
                        k.saklar -> {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = warna.surfaceContainerLow,
                                border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.45f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = k.label,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = warna.onSurface
                                        )
                                        k.bantuan?.let {
                                            Text(
                                                text = it,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = warna.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Switch(
                                        checked = nilai != "false",
                                        onCheckedChange = { vm.isi(k.kunci, it.toString()) }
                                    )
                                }
                            }
                        }

                        k.pilihan != null -> {
                            DropdownPilihan(
                                label = k.label,
                                nilaiTerpilih = nilai,
                                pilihan = k.pilihan,
                                ikon = k.ikon,
                                errorText = fieldError[k.kunci],
                                onPilih = {
                                    vm.isi(k.kunci, it)
                                    hapusErrorField(k.kunci)
                                }
                            )
                        }

                        else -> {
                            val isLastField = idx == kolom.indexOfLast { !it.saklar && it.pilihan == null }
                            BidangTeks(
                                label = k.label,
                                nilai = nilai,
                                ubah = { input ->
                                    val bersih = k.filterInput?.invoke(input) ?: input
                                    vm.isi(k.kunci, bersih)
                                    hapusErrorField(k.kunci)
                                },
                                tipe = k.tipe,
                                ikon = k.ikon,
                                placeholder = k.placeholder,
                                bantuan = k.bantuan,
                                errorText = fieldError[k.kunci],
                                singleLine = k.singleLine,
                                imeAction = if (isLastField && k.singleLine) ImeAction.Done else ImeAction.Next,
                                onDone = if (isLastField) ({ focus.clearFocus() }) else null
                            )
                        }
                    }
                }
            }
        }
    }
}
