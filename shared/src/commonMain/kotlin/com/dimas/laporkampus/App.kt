package com.dimas.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dimas.laporkampus.data.LaporanApi
import com.dimas.laporkampus.data.Sumber
import com.dimas.laporkampus.data.SumberLaporanJaringan
import com.dimas.laporkampus.data.buatClient
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import com.dimas.laporkampus.ui.DaftarScreen
import com.dimas.laporkampus.ui.DaftarViewModel
import com.dimas.laporkampus.ui.FormLaporanScreen
import com.dimas.laporkampus.ui.FormLaporanViewModel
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
        // Satu sumber untuk seluruh aplikasi. Ganti baris ini ke
        // remember { SumberLaporanPalsu() } kalau sedang offline.
        val sumber: Sumber<Laporan> = remember {
            SumberLaporanJaringan(LaporanApi(buatClient()))
        }
        var layar by remember { mutableStateOf(Layar.Daftar) }
        var segarkan by remember { mutableStateOf(0) }

        when (layar) {
            Layar.Daftar -> {
                val vm = viewModel { DaftarViewModel(sumber) }
                DaftarScreen(
                    vm = vm,
                    bukaForm = { layar = Layar.Form },
                    segarkan = segarkan,
                    onProfil = { layar = Layar.Profil },
                    onLatihan = { layar = Layar.Latihan },
                )
            }
            Layar.Form -> {
                val vm = viewModel { FormLaporanViewModel(sumber) }
                FormLaporanScreen(
                    vm = vm,
                    onSelesai = {
                        segarkan++
                        layar = Layar.Daftar
                    },
                    onBatal = { layar = Layar.Daftar },
                )
            }
            Layar.Profil -> ProfileScreen(onKembali = { layar = Layar.Daftar })
            Layar.Latihan -> LatihanScreen(onKembali = { layar = Layar.Daftar })
        }
    }
}
