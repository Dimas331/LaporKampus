package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Versi Langkah 5-6: state dipegang FormLaporan (stateful),
// KolomTeks tetap stateless.
@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    var deskripsi by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Form Laporan (state lokal)", fontSize = 24.sp)

        // State turun: judul/lokasi/deskripsi dikirim ke KolomTeks.
        // Event naik: KolomTeks melaporkan ketikan lewat lambda.
        KolomTeks("Judul", judul, onValueChange = { judul = it })
        KolomTeks("Lokasi", lokasi, onValueChange = { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, onValueChange = { deskripsi = it }, singleLine = false)

        Text("Pratinjau: $judul di $lokasi")
        Text("${judul.length} dari 40 karakter", color = Color.Gray)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // Tombol ini ada di pemilik state, bukan di KolomTeks.
            OutlinedButton(onClick = {
                judul = ""
                lokasi = ""
                deskripsi = ""
            }) {
                Text("Kosongkan")
            }
        }
    }
}
