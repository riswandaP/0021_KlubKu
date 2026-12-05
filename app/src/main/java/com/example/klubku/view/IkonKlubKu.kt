package com.example.klubku.view

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Kumpulan ikon vektor ringan bawaan Compose tanpa menambah dependensi eksternal.
 */
object IkonKlubKu {
    private fun strokeIcon(
        name: String,
        strokeWidth: Float = 2f,
        block: PathBuilder.() -> Unit
    ): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f
    ).apply {
        path(
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = strokeWidth,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathBuilder = block
        )
    }.build()

    val Kembali: ImageVector by lazy {
        strokeIcon("Kembali") {
            moveTo(19f, 12f)
            lineTo(5f, 12f)
            moveTo(12f, 19f)
            lineTo(5f, 12f)
            lineTo(12f, 5f)
        }
    }

    val Tambah: ImageVector by lazy {
        strokeIcon("Tambah", 2.2f) {
            moveTo(12f, 5f)
            lineTo(12f, 19f)
            moveTo(5f, 12f)
            lineTo(19f, 12f)
        }
    }

    val Cari: ImageVector by lazy {
        strokeIcon("Cari") {
            moveTo(18f, 11f)
            arcTo(7f, 7f, 0f, true, true, 4f, 11f)
            arcTo(7f, 7f, 0f, true, true, 18f, 11f)
            moveTo(20f, 20f)
            lineTo(16.2f, 16.2f)
        }
    }

    val Tutup: ImageVector by lazy {
        strokeIcon("Tutup") {
            moveTo(18f, 6f)
            lineTo(6f, 18f)
            moveTo(6f, 6f)
            lineTo(18f, 18f)
        }
    }

    val PanahKanan: ImageVector by lazy {
        strokeIcon("PanahKanan") {
            moveTo(9f, 18f)
            lineTo(15f, 12f)
            lineTo(9f, 6f)
        }
    }

    val Orang: ImageVector by lazy {
        strokeIcon("Orang") {
            moveTo(16f, 8f)
            arcTo(4f, 4f, 0f, true, true, 8f, 8f)
            arcTo(4f, 4f, 0f, true, true, 16f, 8f)
            moveTo(4f, 20f)
            curveTo(4f, 16.5f, 7.6f, 14f, 12f, 14f)
            curveTo(16.4f, 14f, 20f, 16.5f, 20f, 20f)
        }
    }

    val Anggota: ImageVector by lazy {
        strokeIcon("Anggota") {
            moveTo(12.5f, 8.5f)
            arcTo(3.5f, 3.5f, 0f, true, true, 5.5f, 8.5f)
            arcTo(3.5f, 3.5f, 0f, true, true, 12.5f, 8.5f)
            moveTo(2.5f, 19.5f)
            curveTo(2.5f, 16.4f, 5.4f, 14.5f, 9f, 14.5f)
            curveTo(12.6f, 14.5f, 15.5f, 16.4f, 15.5f, 19.5f)
            moveTo(16.5f, 5.5f)
            arcTo(2.8f, 2.8f, 0f, false, true, 16.5f, 11f)
            moveTo(18.2f, 14.8f)
            curveTo(20.1f, 15.5f, 21.5f, 17.2f, 21.5f, 19.5f)
        }
    }

    val Kalender: ImageVector by lazy {
        strokeIcon("Kalender") {
            moveTo(5f, 5f)
            lineTo(19f, 5f)
            curveTo(20.1f, 5f, 21f, 5.9f, 21f, 7f)
            lineTo(21f, 19f)
            curveTo(21f, 20.1f, 20.1f, 21f, 19f, 21f)
            lineTo(5f, 21f)
            curveTo(3.9f, 21f, 3f, 20.1f, 3f, 19f)
            lineTo(3f, 7f)
            curveTo(3f, 5.9f, 3.9f, 5f, 5f, 5f)
            moveTo(3f, 10f)
            lineTo(21f, 10f)
            moveTo(8f, 3f)
            lineTo(8f, 6.5f)
            moveTo(16f, 3f)
            lineTo(16f, 6.5f)
        }
    }

    val Presensi: ImageVector by lazy {
        strokeIcon("Presensi") {
            moveTo(21f, 12f)
            arcTo(9f, 9f, 0f, true, true, 3f, 12f)
            arcTo(9f, 9f, 0f, true, true, 21f, 12f)
            moveTo(8.5f, 12.5f)
            lineTo(11f, 15f)
            lineTo(16f, 9.5f)
        }
    }

    val Inventaris: ImageVector by lazy {
        strokeIcon("Inventaris") {
            moveTo(12f, 3f)
            lineTo(20.5f, 7.5f)
            lineTo(20.5f, 16.5f)
            lineTo(12f, 21f)
            lineTo(3.5f, 16.5f)
            lineTo(3.5f, 7.5f)
            close()
            moveTo(3.5f, 7.5f)
            lineTo(12f, 12f)
            lineTo(20.5f, 7.5f)
            moveTo(12f, 12f)
            lineTo(12f, 21f)
        }
    }

    val Pemakaian: ImageVector by lazy {
        strokeIcon("Pemakaian") {
            moveTo(9f, 4f)
            lineTo(15f, 4f)
            curveTo(15.6f, 4f, 16f, 4.4f, 16f, 5f)
            lineTo(16f, 6.5f)
            lineTo(8f, 6.5f)
            lineTo(8f, 5f)
            curveTo(8f, 4.4f, 8.4f, 4f, 9f, 4f)
            moveTo(16f, 5.5f)
            lineTo(18f, 5.5f)
            curveTo(19.1f, 5.5f, 20f, 6.4f, 20f, 7.5f)
            lineTo(20f, 19f)
            curveTo(20f, 20.1f, 19.1f, 21f, 18f, 21f)
            lineTo(6f, 21f)
            curveTo(4.9f, 21f, 4f, 20.1f, 4f, 19f)
            lineTo(4f, 7.5f)
            curveTo(4f, 6.4f, 4.9f, 5.5f, 6f, 5.5f)
            lineTo(8f, 5.5f)
            moveTo(8.5f, 12f)
            lineTo(15.5f, 12f)
            moveTo(8.5f, 16f)
            lineTo(13.5f, 16f)
        }
    }

    val Rekap: ImageVector by lazy {
        strokeIcon("Rekap") {
            moveTo(6f, 3f)
            lineTo(14.5f, 3f)
            lineTo(19f, 7.5f)
            lineTo(19f, 19f)
            curveTo(19f, 20.1f, 18.1f, 21f, 17f, 21f)
            lineTo(6f, 21f)
            curveTo(4.9f, 21f, 4f, 20.1f, 4f, 19f)
            lineTo(4f, 5f)
            curveTo(4f, 3.9f, 4.9f, 3f, 6f, 3f)
            moveTo(14f, 3f)
            lineTo(14f, 8f)
            lineTo(19f, 8f)
            moveTo(8f, 13f)
            lineTo(15f, 13f)
            moveTo(8f, 16.5f)
            lineTo(12.5f, 16.5f)
        }
    }

    val Keluar: ImageVector by lazy {
        strokeIcon("Keluar") {
            moveTo(9f, 4f)
            lineTo(5.5f, 4f)
            curveTo(4.7f, 4f, 4f, 4.7f, 4f, 5.5f)
            lineTo(4f, 18.5f)
            curveTo(4f, 19.3f, 4.7f, 20f, 5.5f, 20f)
            lineTo(9f, 20f)
            moveTo(15.5f, 8f)
            lineTo(20f, 12f)
            lineTo(15.5f, 16f)
            moveTo(9.5f, 12f)
            lineTo(19.5f, 12f)
        }
    }

    val Ubah: ImageVector by lazy {
        strokeIcon("Ubah") {
            moveTo(16.5f, 3.5f)
            lineTo(20.5f, 7.5f)
            lineTo(8.5f, 19.5f)
            lineTo(4f, 20f)
            lineTo(4.5f, 15.5f)
            close()
            moveTo(14f, 6f)
            lineTo(18f, 10f)
        }
    }

    val Hapus: ImageVector by lazy {
        strokeIcon("Hapus") {
            moveTo(4f, 6.5f)
            lineTo(20f, 6.5f)
            moveTo(9f, 6.5f)
            lineTo(9f, 4.5f)
            curveTo(9f, 3.9f, 9.4f, 3.5f, 10f, 3.5f)
            lineTo(14f, 3.5f)
            curveTo(14.6f, 3.5f, 15f, 3.9f, 15f, 4.5f)
            lineTo(15f, 6.5f)
            moveTo(6.5f, 6.5f)
            lineTo(7.3f, 19.2f)
            curveTo(7.4f, 20.2f, 8.2f, 21f, 9.2f, 21f)
            lineTo(14.8f, 21f)
            curveTo(15.8f, 21f, 16.6f, 20.2f, 16.7f, 19.2f)
            lineTo(17.5f, 6.5f)
            moveTo(10.5f, 11f)
            lineTo(10.5f, 16.5f)
            moveTo(13.5f, 11f)
            lineTo(13.5f, 16.5f)
        }
    }

    val Email: ImageVector by lazy {
        strokeIcon("Email") {
            moveTo(4.5f, 5.5f)
            lineTo(19.5f, 5.5f)
            curveTo(20.6f, 5.5f, 21.5f, 6.4f, 21.5f, 7.5f)
            lineTo(21.5f, 16.5f)
            curveTo(21.5f, 17.6f, 20.6f, 18.5f, 19.5f, 18.5f)
            lineTo(4.5f, 18.5f)
            curveTo(3.4f, 18.5f, 2.5f, 17.6f, 2.5f, 16.5f)
            lineTo(2.5f, 7.5f)
            curveTo(2.5f, 6.4f, 3.4f, 5.5f, 4.5f, 5.5f)
            moveTo(3f, 7f)
            lineTo(12f, 13f)
            lineTo(21f, 7f)
        }
    }

    val Kunci: ImageVector by lazy {
        strokeIcon("Kunci") {
            moveTo(6.5f, 11f)
            lineTo(17.5f, 11f)
            curveTo(18.6f, 11f, 19.5f, 11.9f, 19.5f, 13f)
            lineTo(19.5f, 19f)
            curveTo(19.5f, 20.1f, 18.6f, 21f, 17.5f, 21f)
            lineTo(6.5f, 21f)
            curveTo(5.4f, 21f, 4.5f, 20.1f, 4.5f, 19f)
            lineTo(4.5f, 13f)
            curveTo(4.5f, 11.9f, 5.4f, 11f, 6.5f, 11f)
            moveTo(8f, 11f)
            lineTo(8f, 7.5f)
            arcTo(4f, 4f, 0f, true, true, 16f, 7.5f)
            lineTo(16f, 11f)
        }
    }

    val Telepon: ImageVector by lazy {
        strokeIcon("Telepon") {
            moveTo(6.6f, 3.5f)
            lineTo(9.8f, 3.5f)
            lineTo(11f, 8f)
            lineTo(8.7f, 9.7f)
            curveTo(9.8f, 12.2f, 11.8f, 14.2f, 14.3f, 15.3f)
            lineTo(16f, 13f)
            lineTo(20.5f, 14.2f)
            lineTo(20.5f, 17.4f)
            curveTo(20.5f, 19.1f, 19.1f, 20.5f, 17.4f, 20.5f)
            curveTo(9.7f, 20.1f, 3.9f, 14.3f, 3.5f, 6.6f)
            curveTo(3.5f, 4.9f, 4.9f, 3.5f, 6.6f, 3.5f)
            close()
        }
    }

    val Angkatan: ImageVector by lazy {
        strokeIcon("Angkatan") {
            moveTo(2.5f, 9.5f)
            lineTo(12f, 4.5f)
            lineTo(21.5f, 9.5f)
            lineTo(12f, 14.5f)
            close()
            moveTo(6f, 11.5f)
            lineTo(6f, 16.5f)
            curveTo(6f, 18f, 8.7f, 19.5f, 12f, 19.5f)
            curveTo(15.3f, 19.5f, 18f, 18f, 18f, 16.5f)
            lineTo(18f, 11.5f)
            moveTo(21.5f, 9.5f)
            lineTo(21.5f, 15f)
        }
    }

    val Jam: ImageVector by lazy {
        strokeIcon("Jam") {
            moveTo(21f, 12f)
            arcTo(9f, 9f, 0f, true, true, 3f, 12f)
            arcTo(9f, 9f, 0f, true, true, 21f, 12f)
            moveTo(12f, 7f)
            lineTo(12f, 12f)
            lineTo(15.5f, 14f)
        }
    }

    val Lokasi: ImageVector by lazy {
        strokeIcon("Lokasi") {
            moveTo(12f, 21f)
            curveTo(12f, 21f, 5.5f, 14.8f, 5.5f, 10f)
            arcTo(6.5f, 6.5f, 0f, true, true, 18.5f, 10f)
            curveTo(18.5f, 14.8f, 12f, 21f, 12f, 21f)
            close()
            moveTo(14.5f, 10f)
            arcTo(2.5f, 2.5f, 0f, true, true, 9.5f, 10f)
            arcTo(2.5f, 2.5f, 0f, true, true, 14.5f, 10f)
        }
    }

    val Catatan: ImageVector by lazy {
        strokeIcon("Catatan") {
            moveTo(4f, 6f)
            lineTo(20f, 6f)
            moveTo(4f, 11f)
            lineTo(20f, 11f)
            moveTo(4f, 16f)
            lineTo(14f, 16f)
        }
    }

    val Peringatan: ImageVector by lazy {
        strokeIcon("Peringatan") {
            moveTo(12f, 3.5f)
            lineTo(21.2f, 19.5f)
            lineTo(2.8f, 19.5f)
            close()
            moveTo(12f, 9.5f)
            lineTo(12f, 13.5f)
            moveTo(12f, 16.5f)
            lineTo(12f, 16.6f)
        }
    }

    val Info: ImageVector by lazy {
        strokeIcon("Info") {
            moveTo(21f, 12f)
            arcTo(9f, 9f, 0f, true, true, 3f, 12f)
            arcTo(9f, 9f, 0f, true, true, 21f, 12f)
            moveTo(12f, 11f)
            lineTo(12f, 16f)
            moveTo(12f, 8f)
            lineTo(12f, 8.1f)
        }
    }

    val Perisai: ImageVector by lazy {
        strokeIcon("Perisai") {
            moveTo(12f, 3f)
            lineTo(19.5f, 6f)
            lineTo(19.5f, 11.5f)
            curveTo(19.5f, 16.2f, 16.2f, 19.8f, 12f, 21f)
            curveTo(7.8f, 19.8f, 4.5f, 16.2f, 4.5f, 11.5f)
            lineTo(4.5f, 6f)
            close()
            moveTo(9f, 12f)
            lineTo(11.2f, 14.2f)
            lineTo(15.5f, 9.8f)
        }
    }

    val Mata: ImageVector by lazy {
        strokeIcon("Mata") {
            moveTo(2.5f, 12f)
            curveTo(4.8f, 7.6f, 8.2f, 5.5f, 12f, 5.5f)
            curveTo(15.8f, 5.5f, 19.2f, 7.6f, 21.5f, 12f)
            curveTo(19.2f, 16.4f, 15.8f, 18.5f, 12f, 18.5f)
            curveTo(8.2f, 18.5f, 4.8f, 16.4f, 2.5f, 12f)
            close()
            moveTo(14.8f, 12f)
            arcTo(2.8f, 2.8f, 0f, true, true, 9.2f, 12f)
            arcTo(2.8f, 2.8f, 0f, true, true, 14.8f, 12f)
        }
    }

    val MataTutup: ImageVector by lazy {
        strokeIcon("MataTutup") {
            moveTo(3f, 3f)
            lineTo(21f, 21f)
            moveTo(10.2f, 5.7f)
            curveTo(10.8f, 5.6f, 11.4f, 5.5f, 12f, 5.5f)
            curveTo(15.8f, 5.5f, 19.2f, 7.6f, 21.5f, 12f)
            curveTo(20.6f, 13.8f, 19.4f, 15.3f, 18f, 16.3f)
            moveTo(6f, 7.7f)
            curveTo(4.6f, 8.7f, 3.4f, 10.2f, 2.5f, 12f)
            curveTo(4.8f, 16.4f, 8.2f, 18.5f, 12f, 18.5f)
            curveTo(13.2f, 18.5f, 14.3f, 18.3f, 15.4f, 17.9f)
            moveTo(10f, 10.2f)
            arcTo(2.8f, 2.8f, 0f, false, false, 13.8f, 14f)
        }
    }

    val Segar: ImageVector by lazy {
        strokeIcon("Segar") {
            moveTo(20f, 11f)
            arcTo(8f, 8f, 0f, true, false, 18.3f, 17f)
            moveTo(20f, 5f)
            lineTo(20f, 11f)
            lineTo(14f, 11f)
        }
    }
}
