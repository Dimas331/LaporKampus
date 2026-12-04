package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.platform.rememberAmbilFoto
import com.dimas.laporkampus.platform.rememberBukaPengaturan
import com.dimas.laporkampus.platform.rememberIzinLokasi
import com.dimas.laporkampus.platform.rememberIzinNotifikasi

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel,
    onSelesai: () -> Unit = {},
    onBatal: () -> Unit = {},
) {
    val state by vm.uiState.collectAsState()

    // Peluncur kamera dan izin dibuat di composable, lalu dipanggil tombol.
    val ambilFoto = rememberAmbilFoto { vm.lampirkanFoto(it) }
    val bukaPengaturan = rememberBukaPengaturan()
    val mintaIzinLokasi = rememberIzinLokasi { vm.isiLokasiTerdekat() }
    val mintaIzinNotifikasi = rememberIzinNotifikasi()

    // Izin notifikasi diminta saat pengguna mulai menulis laporan pertama,
    // bukan saat aplikasi baru dibuka.
    LaunchedEffect(state.judul.isNotBlank()) {
        if (state.judul.isNotBlank()) mintaIzinNotifikasi()
    }

    // Begitu laporan terkirim, kembali otomatis ke daftar.
    // Efek samping aman ditaruh di LaunchedEffect, bukan di badan composable.
    LaunchedEffect(state.terkirim) {
        if (state.terkirim) onSelesai()
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            TextButton(onClick = onBatal) { Text("Kembali") }
            Text("Form Laporan", fontSize = 24.sp)
        }

        KolomTeks("Judul", state.judul, vm::ubahJudul)
        state.galatJudul?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, vm::ubahDeskripsi, singleLine = false)
        Text("${state.judul.length} dari 40 karakter")

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = ambilFoto) { Text("Ambil foto bukti") }
            OutlinedButton(onClick = mintaIzinLokasi) { Text("Gedung terdekat") }
        }

        state.foto?.let { Text("Foto terlampir, ${it.size / 1024} KB") }
        if (state.izinFotoDitolak) {
            Text("Izin kamera dimatikan. Tanpa foto, laporan tetap terkirim.")
            bukaPengaturan?.let { buka ->
                TextButton(onClick = buka) { Text("Buka Pengaturan") }
            }
        }
        state.pesanInfo?.let {
            Text(it, color = MaterialTheme.colorScheme.primary)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::kirim, enabled = state.bisaKirim) {
                Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
            }
            OutlinedButton(onClick = vm::kosongkan) { Text("Kosongkan") }
        }

        if (state.terkirim) {
            Text(
                text = state.pesan ?: "Laporan terkirim",
                color = MaterialTheme.colorScheme.primary,
            )
            OutlinedButton(onClick = onSelesai) { Text("Kembali ke daftar") }
        } else {
            state.pesan?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
