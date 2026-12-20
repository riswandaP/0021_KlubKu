package com.example.klubku.view

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.klubku.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Halaman(
    judul: String,
    onKembali: (() -> Unit)? = null,
    onTambah: (() -> Unit)? = null,
    subjudul: String? = null,
    labelTambah: String = "Tambah",
    topBarMinimal: Boolean = false,
    actions: @Composable RowScope.() -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    isi: @Composable ColumnScope.() -> Unit
) {
    val warna = MaterialTheme.colorScheme
    Scaffold(
        containerColor = warna.background,
        topBar = {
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
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    },
                    navigationIcon = {
                        if (onKembali != null) {
                            IconButton(
                                onClick = onKembali,
                                modifier = Modifier.padding(start = 4.dp)
                            ) {
                                Icon(
                                    imageVector = IkonKlubKu.Kembali,
                                    contentDescription = "Kembali"
                                )
                            }
                        }
                    },
                    actions = actions,
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = if (topBarMinimal) warna.background else warna.surfaceContainerLowest,
                        titleContentColor = warna.onSurface,
                        navigationIconContentColor = warna.onSurface,
                        actionIconContentColor = warna.onSurfaceVariant
                    )
                )
                if (!topBarMinimal) {
                    HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.45f), thickness = 1.dp)
                }
            }
        },
        bottomBar = bottomBar,
        floatingActionButton = {
            if (onTambah != null) {
                ExtendedFloatingActionButton(
                    onClick = onTambah,
                    icon = { Icon(IkonKlubKu.Tambah, contentDescription = null) },
                    text = { Text(labelTambah, style = MaterialTheme.typography.labelLarge) },
                    containerColor = warna.primary,
                    contentColor = warna.onPrimary,
                    shape = RoundedCornerShape(16.dp),
                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 3.dp)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = if (topBarMinimal) 8.dp else 16.dp,
                    bottom = if (onTambah != null) 96.dp else 28.dp
                ),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = isi
        )
    }
}

/**
 * Container bottom action bar yang bersih dan responsif terhadap navigation bar.
 */
@Composable
fun BarAksiBawah(
    content: @Composable RowScope.() -> Unit
) {
    val warna = MaterialTheme.colorScheme
    Surface(
        color = warna.surfaceContainerLowest,
        shadowElevation = 6.dp
    ) {
        Column {
            HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.45f), thickness = 1.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .imePadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                content = content
            )
        }
    }
}

/**
 * Logo geometris KlubKu bertema olahraga (emblem perisai dengan huruf K dinamis dan aksen bola).
 */
@Composable
fun KlubKuLogo(
    size: Dp = 56.dp,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val startColor = if (isDark) EmeraldPrimaryBright else EmeraldPrimary
    val endColor = if (isDark) SlateDarkContainer else SlateSecondary

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.28f))
            .background(Brush.linearGradient(listOf(startColor, endColor))),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.64f)) {
            val w = this.size.width
            val h = this.size.height
            drawRoundRect(
                color = Color.White.copy(alpha = 0.26f),
                topLeft = Offset(0f, 0f),
                size = Size(w, h),
                cornerRadius = CornerRadius(w * 0.24f, w * 0.24f),
                style = Stroke(width = w * 0.08f)
            )
            val kPath = Path().apply {
                moveTo(w * 0.30f, h * 0.24f)
                lineTo(w * 0.30f, h * 0.76f)
                moveTo(w * 0.72f, h * 0.26f)
                lineTo(w * 0.36f, h * 0.50f)
                lineTo(w * 0.72f, h * 0.74f)
            }
            drawPath(
                path = kPath,
                color = Color.White,
                style = Stroke(width = w * 0.115f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            drawCircle(
                color = AmberDarkTertiary,
                radius = w * 0.105f,
                center = Offset(w * 0.74f, h * 0.22f)
            )
        }
    }
}

/**
 * Lencana tanggal dua warna bergaya kalender mini untuk kartu sesi latihan.
 */
@Composable
fun LencanaKalender(
    hari: String,
    bulan: String,
    besar: Boolean = false
) {
    val warna = MaterialTheme.colorScheme
    val lebar = if (besar) 58.dp else 50.dp
    val tinggiHeader = if (besar) 20.dp else 17.dp
    val tinggiBody = if (besar) 40.dp else 35.dp

    Surface(
        modifier = Modifier.width(lebar),
        shape = RoundedCornerShape(if (besar) 14.dp else 12.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, warna.primary.copy(alpha = 0.25f)),
        shadowElevation = 0.5.dp
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(tinggiHeader)
                    .background(warna.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = bulan,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = if (besar) 10.sp else 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp
                    ),
                    color = warna.onPrimary
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(tinggiBody),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = hari,
                    style = if (besar) {
                        MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    } else {
                        MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    },
                    color = warna.onSurface
                )
            }
        }
    }
}

/**
 * Avatar lingkaran inisial pengguna/anggota.
 */
@Composable
fun AvatarInisial(
    inisial: String,
    aktif: Boolean = true,
    size: Dp = 46.dp,
    gradien: Boolean = false
) {
    val warna = MaterialTheme.colorScheme
    val isDark = isSystemInDarkTheme()
    val brush = if (gradien) {
        Brush.linearGradient(
            if (isDark) listOf(EmeraldPrimaryBright, SlateDarkContainer)
            else listOf(EmeraldPrimary, SlateSecondary)
        )
    } else null

    val bg = when {
        !aktif -> if (isDark) InactiveContainerDark else InactiveContainerLight
        else -> warna.primaryContainer
    }
    val fg = when {
        gradien -> Color.White
        !aktif -> if (isDark) warna.onSurfaceVariant else InactiveNeutral
        else -> warna.onPrimaryContainer
    }

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .then(
                if (brush != null) Modifier.background(brush)
                else Modifier.background(bg)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = inisial.take(2).uppercase(),
            style = if (size >= 64.dp) {
                MaterialTheme.typography.headlineLarge
            } else {
                MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            },
            color = fg
        )
    }
}

enum class JenisPesan { Error, Sukses, Info }

@Composable
fun KartuPesan(
    pesan: String,
    jenis: JenisPesan = JenisPesan.Error,
    modifier: Modifier = Modifier,
    aksiLabel: String? = null,
    onAksi: (() -> Unit)? = null
) {
    val isDark = isSystemInDarkTheme()
    val warna = MaterialTheme.colorScheme
    val (bg, fg, icon) = when (jenis) {
        JenisPesan.Error -> Triple(
            warna.errorContainer,
            warna.onErrorContainer,
            IkonKlubKu.Peringatan
        )
        JenisPesan.Sukses -> Triple(
            if (isDark) SuccessContainerDark else SuccessContainerLight,
            if (isDark) OnSuccessContainerDark else OnSuccessContainerLight,
            IkonKlubKu.Presensi
        )
        JenisPesan.Info -> Triple(
            warna.secondaryContainer,
            warna.onSecondaryContainer,
            IkonKlubKu.Info
        )
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = bg
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = pesan,
                style = MaterialTheme.typography.bodyMedium,
                color = fg,
                modifier = Modifier.weight(1f)
            )
            if (aksiLabel != null && onAksi != null) {
                TextButton(
                    onClick = onAksi,
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(aksiLabel, color = fg, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
fun LabelStatus(
    teks: String,
    latar: Color,
    warnaTeks: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = latar
    ) {
        Text(
            text = teks,
            style = MaterialTheme.typography.labelSmall,
            color = warnaTeks,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            maxLines = 1
        )
    }
}

@Composable
fun PillStatusAktif(
    aktif: Boolean,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val warna = MaterialTheme.colorScheme
    LabelStatus(
        teks = if (aktif) "Aktif" else "Nonaktif",
        latar = if (aktif) {
            if (isDark) SuccessContainerDark else SuccessContainerLight
        } else {
            if (isDark) InactiveContainerDark else InactiveContainerLight
        },
        warnaTeks = if (aktif) {
            if (isDark) SuccessGreenDark else SuccessGreen
        } else {
            if (isDark) warna.onSurfaceVariant else InactiveNeutral
        },
        modifier = modifier
    )
}

@Composable
fun PillStatusPresensi(
    status: String,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val warna = MaterialTheme.colorScheme
    val low = status.trim().lowercase()
    val (label, bg, fg) = when (low) {
        "hadir" -> Triple(
            "Hadir",
            if (isDark) SuccessContainerDark else SuccessContainerLight,
            if (isDark) SuccessGreenDark else SuccessGreen
        )
        "izin" -> Triple(
            "Izin",
            if (isDark) WarningContainerDark else WarningContainerLight,
            if (isDark) WarningAmberDark else WarningAmber
        )
        "alpa" -> Triple(
            "Alpa",
            warna.errorContainer,
            warna.onErrorContainer
        )
        else -> Triple(
            status.replaceFirstChar { it.uppercase() },
            warna.surfaceVariant,
            warna.onSurfaceVariant
        )
    }
    LabelStatus(teks = label, latar = bg, warnaTeks = fg, modifier = modifier)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownPilihan(
    label: String,
    nilaiTerpilih: String,
    pilihan: List<Pair<String, String>>,
    onPilih: (String) -> Unit,
    modifier: Modifier = Modifier,
    ikon: ImageVector? = null,
    errorText: String? = null
) {
    var terbuka by remember { mutableStateOf(false) }
    val warna = MaterialTheme.colorScheme
    val teksTerpilih = pilihan.firstOrNull { it.first == nilaiTerpilih }?.second.orEmpty()

    ExposedDropdownMenuBox(
        expanded = terbuka,
        onExpandedChange = { terbuka = !terbuka },
        modifier = modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = teksTerpilih,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            placeholder = { Text("Pilih $label", color = warna.onSurfaceVariant.copy(alpha = 0.65f)) },
            leadingIcon = ikon?.let {
                {
                    Icon(
                        imageVector = it,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = terbuka) },
            supportingText = if (!errorText.isNullOrBlank()) { { Text(errorText) } } else null,
            isError = !errorText.isNullOrBlank(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = warna.primary,
                unfocusedBorderColor = warna.outlineVariant,
                focusedContainerColor = warna.surfaceContainerLowest,
                unfocusedContainerColor = warna.surfaceContainerLow.copy(alpha = 0.4f),
                focusedLeadingIconColor = warna.primary,
                unfocusedLeadingIconColor = warna.onSurfaceVariant,
                errorBorderColor = warna.error
            ),
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
        )

        ExposedDropdownMenu(
            expanded = terbuka,
            onDismissRequest = { terbuka = false },
            containerColor = warna.surfaceContainerLowest
        ) {
            if (pilihan.isEmpty()) {
                DropdownMenuItem(
                    text = {
                        Text(
                            text = "Belum ada pilihan tersedia",
                            style = MaterialTheme.typography.bodyMedium,
                            color = warna.onSurfaceVariant
                        )
                    },
                    onClick = { terbuka = false },
                    enabled = false
                )
            } else {
                pilihan.forEach { (id, nama) ->
                    val dipilih = id == nilaiTerpilih
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = nama,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (dipilih) FontWeight.SemiBold else FontWeight.Normal
                                ),
                                color = if (dipilih) warna.primary else warna.onSurface
                            )
                        },
                        onClick = {
                            onPilih(id)
                            terbuka = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun BidangTeks(
    label: String,
    nilai: String,
    ubah: (String) -> Unit,
    modifier: Modifier = Modifier,
    tipe: KeyboardType = KeyboardType.Text,
    ikon: ImageVector? = null,
    placeholder: String? = null,
    bantuan: String? = null,
    errorText: String? = null,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else 4,
    imeAction: ImeAction = ImeAction.Next,
    onDone: (() -> Unit)? = null
) {
    var sandiTerlihat by remember { mutableStateOf(false) }
    val isPassword = tipe == KeyboardType.Password
    val warna = MaterialTheme.colorScheme

    OutlinedTextField(
        value = nilai,
        onValueChange = ubah,
        label = { Text(label) },
        placeholder = placeholder?.let { { Text(it, color = warna.onSurfaceVariant.copy(alpha = 0.65f)) } },
        leadingIcon = ikon?.let {
            {
                Icon(
                    imageVector = it,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        },
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { sandiTerlihat = !sandiTerlihat }) {
                    Icon(
                        imageVector = if (sandiTerlihat) IkonKlubKu.MataTutup else IkonKlubKu.Mata,
                        contentDescription = if (sandiTerlihat) "Sembunyikan password" else "Tampilkan password",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        } else null,
        supportingText = when {
            !errorText.isNullOrBlank() -> { { Text(errorText) } }
            !bantuan.isNullOrBlank() -> { { Text(bantuan) } }
            else -> null
        },
        isError = !errorText.isNullOrBlank(),
        singleLine = singleLine,
        maxLines = maxLines,
        keyboardOptions = KeyboardOptions(keyboardType = tipe, imeAction = imeAction),
        keyboardActions = KeyboardActions(
            onDone = { onDone?.invoke() },
            onSearch = { onDone?.invoke() }
        ),
        visualTransformation = if (isPassword && !sandiTerlihat) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = warna.primary,
            unfocusedBorderColor = warna.outlineVariant,
            focusedContainerColor = warna.surfaceContainerLowest,
            unfocusedContainerColor = warna.surfaceContainerLow.copy(alpha = 0.4f),
            focusedLeadingIconColor = warna.primary,
            unfocusedLeadingIconColor = warna.onSurfaceVariant,
            errorBorderColor = warna.error,
            errorLeadingIconColor = warna.error
        ),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun BarisInfo(
    label: String,
    nilai: String,
    ikon: ImageVector? = null,
    tampilDivider: Boolean = true
) {
    val warna = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (ikon != null) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(warna.primaryContainer.copy(alpha = 0.55f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = ikon,
                        contentDescription = null,
                        tint = warna.primary,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = warna.onSurfaceVariant
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = nilai,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = warna.onSurface
                )
            }
        }
        if (tampilDivider) {
            HorizontalDivider(color = warna.outlineVariant.copy(alpha = 0.45f), thickness = 1.dp)
        }
    }
}

@Composable
fun KartuKosong(
    judul: String,
    keterangan: String,
    ikon: ImageVector = IkonKlubKu.Info,
    modifier: Modifier = Modifier
) {
    val warna = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = warna.surfaceContainerLowest,
        border = BorderStroke(1.dp, warna.outlineVariant.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 34.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(warna.primaryContainer.copy(alpha = 0.6f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = ikon,
                    contentDescription = null,
                    tint = warna.primary,
                    modifier = Modifier.size(26.dp)
                )
            }
            Text(
                text = judul,
                style = MaterialTheme.typography.titleMedium,
                color = warna.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = keterangan,
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun DialogHapus(
    judul: String = "Hapus data?",
    isi: String = "Data yang dihapus tidak dapat dikembalikan.",
    onKonfirmasi: () -> Unit,
    onBatal: () -> Unit
) {
    val warna = MaterialTheme.colorScheme
    AlertDialog(
        onDismissRequest = onBatal,
        containerColor = warna.surfaceContainerLowest,
        shape = RoundedCornerShape(22.dp),
        icon = {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape)
                    .background(warna.errorContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = IkonKlubKu.Hapus,
                    contentDescription = null,
                    tint = warna.error,
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        title = {
            Text(
                text = judul,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Text(
                text = isi,
                style = MaterialTheme.typography.bodyMedium,
                color = warna.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        },
        confirmButton = {
            Button(
                onClick = onKonfirmasi,
                colors = ButtonDefaults.buttonColors(
                    containerColor = warna.error,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Hapus")
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = onBatal,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, warna.outlineVariant)
            ) {
                Text("Batal", color = warna.onSurface)
            }
        }
    )
}

@Composable
fun TombolUtama(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    teksLoading: String = "Memproses...",
    ikon: ImageVector? = null
) {
    Button(
        onClick = onClick,
        enabled = enabled && !loading,
        shape = RoundedCornerShape(14.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.2.dp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(10.dp))
            Text(teksLoading, style = MaterialTheme.typography.labelLarge)
        } else {
            if (ikon != null) {
                Icon(
                    imageVector = ikon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(teks, style = MaterialTheme.typography.labelLarge)
        }
    }
}
