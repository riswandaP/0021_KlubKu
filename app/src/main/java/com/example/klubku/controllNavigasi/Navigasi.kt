package com.example.klubku.controllNavigasi

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.klubku.KlubKuApp
import com.example.klubku.modeldata.*
import com.example.klubku.repositori.Token
import com.example.klubku.view.*
import com.example.klubku.view.route.Route
import com.example.klubku.viewmodel.*
import com.google.gson.JsonObject
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

private data class Status(val token: Token?)

private val ruteMenu = mapOf(
    "Anggota" to "anggota", "Sesi Latihan" to "sesi", "Presensi" to "presensi",
    "Inventaris" to "inventaris", "Pemakaian" to "pemakaian", "Rekap Tersimpan" to "rekap"
)

@Composable
fun AplikasiKlubKu() {
    val repo = (LocalContext.current.applicationContext as KlubKuApp).container.authRepositori
    val status by remember { repo.token.map { Status(it) } }.collectAsState(initial = null)
    val scope = rememberCoroutineScope()
    val s = status ?: return // DataStore belum selesai dibaca
    val token = s.token

    if (token == null) {
        val nav = rememberNavController()
        NavHost(nav, startDestination = Route.LOGIN) {
            composable(Route.LOGIN) { LoginView(onRegister = { nav.navigate(Route.REGISTER) }) }
            composable(Route.REGISTER) { RegisterView(onKembali = { nav.popBackStack() }) }
        }
    } else {
        val nav = rememberNavController()
        val pengurus = token.role == "pengurus"
        NavHost(nav, startDestination = Route.BERANDA) {
            composable(Route.BERANDA) {
                BerandaView(
                    role = token.role,
                    onMenu = { nav.navigate(ruteMenu.getValue(it)) },
                    onProfil = { nav.navigate(Route.PROFIL) },
                    onLogout = { scope.launch { repo.logout() } }
                )
            }
            composable(Route.PROFIL) { ProfilView(onKembali = { nav.popBackStack() }) }

            modul<SesiViewModel, SesiLatihan>(
                nav, "sesi", "Sesi Latihan", "Cari judul, lokasi, atau tanggal", pengurus, pengurus, { it.id },
                { kolomSesi }, ::ringkasSesi, ::barisSesi, ::formSesi, { f, _ -> susunSesi(f) },
                validasi = { f, _ -> validasiSesi(f) },
                lencana = ::lencanaSesi,
                ikonLabel = ::ikonDetailSesi,
                tambahan = { TambahanSesi(it, pengurus) }
            ) { viewModel(factory = PenyediaViewModel.Factory) }

            modul<PresensiViewModel, Presensi>(
                nav, "presensi", "Presensi", "Cari nama, sesi, atau status", true, pengurus, { it.id },
                { baru -> kolomPresensi(baru, pengurus) }, ::ringkasPresensi, ::barisPresensi, ::formPresensi,
                { f, baru -> susunPresensi(f, baru, pengurus) },
                validasi = { f, baru -> validasiPresensi(f, baru, pengurus) },
                lencana = ::lencanaPresensi,
                ikonLabel = ::ikonDetailPresensi
            ) { viewModel(factory = PenyediaViewModel.Factory) }

            modul<InventarisViewModel, Inventaris>(
                nav, "inventaris", "Inventaris", "Cari nama atau kategori", pengurus, pengurus, { it.id },
                { kolomInventaris }, ::ringkasInventaris, ::barisInventaris, ::formInventaris,
                { f, _ -> susunInventaris(f) },
                validasi = { f, _ -> validasiInventaris(f) },
                lencana = ::lencanaInventaris,
                ikonLabel = ::ikonDetailInventaris
            ) { viewModel(factory = PenyediaViewModel.Factory) }

            if (pengurus) {
                modul<AnggotaViewModel, Anggota>(
                    nav, "anggota", "Anggota", "Cari nama atau angkatan", true, true, { it.id },
                    { kolomAnggota }, ::ringkasAnggota, ::barisAnggota, ::formAnggota, ::susunAnggota,
                    validasi = ::validasiAnggota,
                    lencana = ::lencanaAnggota,
                    ikonLabel = ::ikonDetailAnggota
                ) { viewModel(factory = PenyediaViewModel.Factory) }

                modul<PemakaianViewModel, Pemakaian>(
                    nav, "pemakaian", "Pemakaian", "Cari barang atau sesi", true, true, { it.id },
                    { kolomPemakaian() }, ::ringkasPemakaian, ::barisPemakaian, ::formPemakaian,
                    { f, _ -> susunPemakaian(f) },
                    validasi = { f, _ -> validasiPemakaian(f) },
                    lencana = ::lencanaPemakaian,
                    ikonLabel = ::ikonDetailPemakaian
                ) { viewModel(factory = PenyediaViewModel.Factory) }

                composable("rekap") {
                    DaftarRekapView(
                        viewModel(factory = PenyediaViewModel.Factory),
                        onBuka = { nav.navigate("rekap/$it") },
                        onKembali = { nav.popBackStack() }
                    )
                }
                composable("rekap/{nama}") {
                    IsiRekapView(
                        it.arguments?.getString("nama")!!,
                        viewModel(factory = PenyediaViewModel.Factory),
                        onKembali = { nav.popBackStack() }
                    )
                }
            }
        }
    }
}

@Composable
private fun pilihanSesi(): List<Pair<String, String>> {
    val vm: SesiViewModel = viewModel(factory = PenyediaViewModel.Factory)
    val s by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.cari("") }
    return s.daftar.map { it.id.toString() to ringkasSesi(it).let { r -> "${r.first} (${r.second})" } }
}

@Composable
private fun kolomPresensi(baru: Boolean, pengurus: Boolean): List<Kolom> {
    val kolom = mutableListOf<Kolom>()
    if (baru) kolom += Kolom("sesi_id", "Sesi", pilihan = pilihanSesi(), ikon = IkonKlubKu.Kalender)
    if (baru && pengurus) {
        val vm: AnggotaViewModel = viewModel(factory = PenyediaViewModel.Factory)
        val s by vm.state.collectAsState()
        LaunchedEffect(Unit) { vm.cari("") }
        kolom += Kolom("user_id", "Anggota", pilihan = s.daftar.map { it.id.toString() to it.nama }, ikon = IkonKlubKu.Orang)
    }
    val status = listOf("hadir" to "Hadir", "izin" to "Izin")
    kolom += Kolom("status", "Status", pilihan = if (pengurus) status + ("alpa" to "Alpa") else status, ikon = IkonKlubKu.Presensi)
    kolom += Kolom("keterangan", "Keterangan", ikon = IkonKlubKu.Catatan, placeholder = "Opsional", singleLine = false)
    return kolom
}

@Composable
private fun kolomPemakaian(): List<Kolom> {
    val vm: InventarisViewModel = viewModel(factory = PenyediaViewModel.Factory)
    val s by vm.state.collectAsState()
    LaunchedEffect(Unit) { vm.cari("") }
    val barang = s.daftar.filter { it.jenis == "habis_pakai" }
        .map { it.id.toString() to "${it.nama} (stok ${it.stok})" }
    return listOf(
        Kolom("sesi_id", "Sesi", pilihan = pilihanSesi(), ikon = IkonKlubKu.Kalender),
        Kolom("inventaris_id", "Barang habis pakai", pilihan = barang, ikon = IkonKlubKu.Inventaris),
        Kolom("jumlah", "Jumlah", androidx.compose.ui.text.input.KeyboardType.Number, ikon = IkonKlubKu.Pemakaian, placeholder = "Masukkan jumlah"),
        Kolom("catatan", "Catatan", ikon = IkonKlubKu.Catatan, placeholder = "Opsional", singleLine = false)
    )
}

// Presensi, pemakaian, dan ekspor rekap pada detail sesi
@Composable
private fun TambahanSesi(sesi: SesiLatihan, pengurus: Boolean) {
    val warna = MaterialTheme.colorScheme
    val presensiVm: PresensiViewModel = viewModel(factory = PenyediaViewModel.Factory)
    val presensi by presensiVm.state.collectAsState()
    LaunchedEffect(sesi.id) { presensiVm.cari("") }
    val daftarPresensi = presensi.daftar.filter { it.sesiId == sesi.id }

    Spacer(Modifier.height(2.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Presensi Sesi",
            style = MaterialTheme.typography.titleSmall,
            color = warna.onSurfaceVariant
        )
        LabelStatus(
            teks = "${daftarPresensi.size} orang",
            latar = warna.primaryContainer.copy(alpha = 0.7f),
            warnaTeks = warna.onPrimaryContainer
        )
    }

    presensi.pesan?.let { KartuPesan(pesan = it, jenis = JenisPesan.Error) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
    ) {
        if (daftarPresensi.isEmpty()) {
            Text(
                text = "Belum ada presensi pada sesi ini.",
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                daftarPresensi.forEachIndexed { idx, p ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AvatarInisial(inisial = p.nama.trim().firstOrNull()?.uppercase() ?: "P", size = 36.dp)
                        Text(
                            text = p.nama,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = warna.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        PillStatusPresensi(status = p.status)
                    }
                    if (idx < daftarPresensi.lastIndex) {
                        HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.4f))
                    }
                }
            }
        }
    }

    if (!pengurus) return

    val pakaiVm: PemakaianViewModel = viewModel(factory = PenyediaViewModel.Factory)
    val pakai by pakaiVm.state.collectAsState()
    LaunchedEffect(sesi.id) { pakaiVm.cari("") }
    val daftarPakai = pakai.daftar.filter { it.sesiId == sesi.id }

    Spacer(Modifier.height(2.dp))
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Pemakaian Inventaris",
            style = MaterialTheme.typography.titleSmall,
            color = warna.onSurfaceVariant
        )
        LabelStatus(
            teks = "${daftarPakai.size} item",
            latar = warna.secondaryContainer,
            warnaTeks = warna.onSecondaryContainer
        )
    }

    pakai.pesan?.let { KartuPesan(pesan = it, jenis = JenisPesan.Error) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.5f))
    ) {
        if (daftarPakai.isEmpty()) {
            Text(
                text = "Belum ada pemakaian inventaris pada sesi ini.",
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant,
                modifier = Modifier.padding(16.dp)
            )
        } else {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                daftarPakai.forEachIndexed { idx, p ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = p.namaInventaris,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = warna.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        LabelStatus(
                            teks = "${p.jumlah} unit",
                            latar = warna.primaryContainer.copy(alpha = 0.7f),
                            warnaTeks = warna.onPrimaryContainer
                        )
                    }
                    if (idx < daftarPakai.lastIndex) {
                        HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.4f))
                    }
                }
            }
        }
    }

    val rekapVm: RekapViewModel = viewModel(factory = PenyediaViewModel.Factory)
    val rekap by rekapVm.state.collectAsState()
    Spacer(Modifier.height(2.dp))
    OutlinedButton(
        onClick = { rekapVm.ekspor(sesi) },
        enabled = !rekap.loading,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 50.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, warna.primary.copy(alpha = 0.5f))
    ) {
        if (rekap.loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp
            )
            Spacer(Modifier.width(8.dp))
            Text("Mengekspor...", style = MaterialTheme.typography.labelLarge)
        } else {
            Icon(IkonKlubKu.Rekap, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Ekspor Rekap", style = MaterialTheme.typography.labelLarge)
        }
    }
    rekap.pesan?.let { pesan ->
        KartuPesan(
            pesan = pesan,
            jenis = if (pesan.startsWith("Tersimpan:")) JenisPesan.Sukses else JenisPesan.Error
        )
    }
}

// Rute daftar, detail, dan form untuk satu modul CRUD
private fun <VM : CrudViewModel<T>, T> NavGraphBuilder.modul(
    nav: NavController, rute: String, judul: String, petunjuk: String,
    bolehTambah: Boolean, bolehUbah: Boolean,
    idDari: (T) -> Int, kolom: @Composable (Boolean) -> List<Kolom>,
    ringkas: (T) -> Pair<String, String>, baris: (T) -> List<Pair<String, String>>,
    keForm: (T) -> Map<String, String>, susun: (Map<String, String>, Boolean) -> JsonObject,
    validasi: ((Map<String, String>, Boolean) -> Map<String, String>)? = null,
    lencana: ((T) -> LencanaItem)? = null,
    ikonLabel: (String) -> ImageVector? = { null },
    tambahan: @Composable (T) -> Unit = {},
    buatVm: @Composable () -> VM
) {
    composable(rute) {
        DaftarView(
            judul, petunjuk, buatVm(), ringkas,
            onBuka = { nav.navigate("$rute/detail/${idDari(it)}") },
            onTambah = if (bolehTambah) ({ nav.navigate("$rute/form/0") }) else null,
            onKembali = { nav.popBackStack() },
            lencana = lencana
        )
    }
    composable("$rute/detail/{id}") {
        val id = it.arguments?.getString("id")!!.toInt()
        DetailView(
            "Detail $judul", id, buatVm(), baris,
            onUbah = if (bolehUbah) ({ nav.navigate("$rute/form/$id") }) else null,
            onKembali = { nav.popBackStack() },
            ikonLabel = ikonLabel,
            lencana = lencana,
            tambahan = tambahan
        )
    }
    composable("$rute/form/{id}") {
        val id = it.arguments?.getString("id")!!.toInt().takeIf { n -> n > 0 }
        FormView(
            if (id == null) "Tambah $judul" else "Ubah $judul", id, buatVm(), kolom(id == null), keForm,
            susun = { f -> susun(f, id == null) },
            onKembali = { nav.popBackStack() },
            validasi = validasi?.let { v -> { f -> v(f, id == null) } }
        )
    }
}
