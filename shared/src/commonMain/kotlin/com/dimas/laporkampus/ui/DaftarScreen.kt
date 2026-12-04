package com.dimas.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    val memuat by vm.memuat.collectAsState()

    // Dipakai setelah form berhasil mengirim.
    LaunchedEffect(segarkan) {
        if (segarkan > 0) vm.segarkan()
    }

    when {
        memuat && laporan.isEmpty() -> Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator()
        }
        laporan.isEmpty() && pesan != null -> PesanGagal(pesan!!, vm::segarkan)
        laporan.isEmpty() -> PesanKosong(vm::segarkan)
        else -> Column(Modifier.fillMaxSize()) {
            pesan?.let { teks ->
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .background(Color(0xFFF6EDCF))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(teks, Modifier.weight(1f))
                    TextButton(onClick = vm::segarkan) { Text("Coba lagi") }
                }
            }
            Box(Modifier.weight(1f)) {
                LayarUtama(
                    semua = laporan,
                    onTambah = bukaForm,
                    onPilih = { bukaDetail(it.id) },
                    onProfil = onProfil,
                    onLatihan = onLatihan,
                )
            }
        }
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
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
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
