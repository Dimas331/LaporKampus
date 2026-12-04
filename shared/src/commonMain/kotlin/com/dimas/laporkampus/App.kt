package com.dimas.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.dimas.laporkampus.data.PenyimpananLaporan
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import com.dimas.laporkampus.ui.FormLaporanScreen
import com.dimas.laporkampus.ui.LayarUtama
import com.dimas.laporkampus.ui.latihan.LatihanScreen
import com.dimas.laporkampus.ui.profile.ProfileScreen

fun contohLaporan(): List<Laporan> = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Lampu kelas mati", "GKU 1 R101", null),
    Laporan(5, "Kursi rusak", "GKU 2 R202", null, StatusLaporan.Diproses("Bu Sari")),
    Laporan(6, "Wifi lemot", "Perpustakaan", null),
    Laporan(7, "Pintu macet", "GKU 3 R301", null, StatusLaporan.Selesai("Pintu diperbaiki")),
    Laporan(8, "Proyektor buram", "GKU 1 R202", null),
    Laporan(9, "AC bocor", "GKU 2 R101", null, StatusLaporan.Ditolak("Bukan kerusakan")),
    Laporan(10, "Lampu toilet mati", "GKU 1", null),
)

enum class Layar { Daftar, Form, Profil, Latihan }

@Composable
@Preview
fun App() {
    MaterialTheme {
        val daftar by PenyimpananLaporan.daftar.collectAsState()
        var layar by remember { mutableStateOf(Layar.Daftar) }

        when (layar) {
            Layar.Daftar -> LayarUtama(
                semua = daftar,
                onTambah = { layar = Layar.Form },
                onProfil = { layar = Layar.Profil },
                onLatihan = { layar = Layar.Latihan },
            )
            Layar.Form -> FormLaporanScreen(
                onSelesai = { layar = Layar.Daftar },
                onBatal = { layar = Layar.Daftar },
            )
            Layar.Profil -> ProfileScreen(onKembali = { layar = Layar.Daftar })
            Layar.Latihan -> LatihanScreen(onKembali = { layar = Layar.Daftar })
        }
    }
}
