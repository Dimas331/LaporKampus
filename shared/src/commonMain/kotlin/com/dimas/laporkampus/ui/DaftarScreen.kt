package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaForm: () -> Unit,
    bukaDetail: (Int) -> Unit = {},
    segarkan: Int = 0,
    onProfil: () -> Unit = {},
    onLatihan: () -> Unit = {},
) {
    val state by vm.uiState.collectAsState()

    // Dipakai setelah form berhasil mengirim, supaya daftar dimuat ulang.
    LaunchedEffect(segarkan) {
        if (segarkan > 0) vm.muat()
    }

    when (val s = state) {
        DaftarUiState.Memuat -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        is DaftarUiState.Berhasil -> LayarUtama(
            semua = s.laporan,
            onTambah = bukaForm,
            onPilih = { bukaDetail(it.id) },
            onProfil = onProfil,
            onLatihan = onLatihan,
        )
        is DaftarUiState.Gagal -> PesanGagal(s.pesan, vm::muat)
        DaftarUiState.Kosong -> PesanKosong(vm::muat)
    }
}

@Composable
private fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(pesan)
        Button(onClick = onCobaLagi, modifier = Modifier) { Text("Coba lagi") }
    }
}

@Composable
private fun PesanKosong(onMuatUlang: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text("Belum ada laporan")
        Button(onClick = onMuatUlang) { Text("Muat ulang") }
    }
}
