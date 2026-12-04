package com.dimas.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.dimas.laporkampus.data.LaporanApi
import com.dimas.laporkampus.data.PenyimpananDraf
import com.dimas.laporkampus.data.SumberLaporanOffline
import com.dimas.laporkampus.data.buatClient
import com.dimas.laporkampus.db.LaporKampusDb
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import com.dimas.laporkampus.nav.RuteAsisten
import com.dimas.laporkampus.nav.RuteBeranda
import com.dimas.laporkampus.nav.RuteDetail
import com.dimas.laporkampus.nav.RuteForm
import com.dimas.laporkampus.nav.RuteProfil
import com.dimas.laporkampus.nav.TAB
import com.dimas.laporkampus.nav.pindahTab
import com.dimas.laporkampus.platform.Pemberitahu
import com.dimas.laporkampus.platform.PemberitahuPalsu
import com.dimas.laporkampus.platform.PenyediaLokasi
import com.dimas.laporkampus.platform.PenyediaLokasiPalsu
import com.dimas.laporkampus.ui.DaftarScreen
import com.dimas.laporkampus.ui.DaftarViewModel
import com.dimas.laporkampus.ui.DetailViewModel
import com.dimas.laporkampus.ui.FormLaporanScreen
import com.dimas.laporkampus.ui.FormLaporanViewModel
import com.dimas.laporkampus.ui.LayarDetail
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

@Composable
fun App(
    db: LaporKampusDb,
    pemberitahu: Pemberitahu = PemberitahuPalsu(),
    penyediaLokasi: PenyediaLokasi = PenyediaLokasiPalsu(),
) {
    MaterialTheme {
        // Database jadi satu sumber kebenaran. Jaringan cuma menyegarkan isinya.
        val sumber = remember {
            SumberLaporanOffline(db, LaporanApi(buatClient()))
        }
        val penyimpananDraf = remember { PenyimpananDraf(db) }
        val nav = rememberNavController()
        var segarkan by remember { mutableIntStateOf(0) }
        val entry by nav.currentBackStackEntryAsState()
        val ruteAktif = entry?.destination
        val tampilkanTab = ruteAktif?.hasRoute(RuteBeranda::class) == true ||
            ruteAktif?.hasRoute(RuteAsisten::class) == true ||
            ruteAktif?.hasRoute(RuteProfil::class) == true

        Scaffold(
            bottomBar = {
                if (tampilkanTab) {
                    NavigationBar {
                        TAB.forEach { tab ->
                            NavigationBarItem(
                                selected = ruteAktif.hasRoute(tab.rute::class),
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { Text(tab.ikon) },
                                label = { Text(tab.label) },
                            )
                        }
                    }
                }
            },
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding),
            ) {
                composable<RuteBeranda> {
                    val vm = viewModel { DaftarViewModel(sumber) }
                    DaftarScreen(
                        vm = vm,
                        bukaForm = { nav.navigate(RuteForm) },
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        segarkan = segarkan,
                        onProfil = { pindahTab(nav, RuteProfil) },
                        onLatihan = { pindahTab(nav, RuteAsisten) },
                    )
                }
                composable<RuteDetail> { e ->
                    val rute = e.toRoute<RuteDetail>()
                    val vm = viewModel { DetailViewModel(rute.id, sumber, pemberitahu) }
                    val state by vm.uiState.collectAsState()
                    LayarDetail(state, kembali = { nav.popBackStack() })
                }
                composable<RuteForm> {
                    val vm = viewModel { FormLaporanViewModel(sumber, penyimpananDraf, penyediaLokasi) }
                    FormLaporanScreen(
                        vm = vm,
                        onSelesai = {
                            segarkan++
                            nav.popBackStack()
                        },
                        onBatal = { nav.popBackStack() },
                    )
                }
                composable<RuteAsisten> {
                    LatihanScreen(onKembali = { pindahTab(nav, RuteBeranda) })
                }
                composable<RuteProfil> {
                    ProfileScreen(onKembali = { pindahTab(nav, RuteBeranda) })
                }
            }
        }
    }
}
