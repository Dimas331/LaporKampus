package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// ===== Langkah 1: sengaja salah =====
// Variabel biasa bukan state. Layar tidak pernah menggambar ulang,
// tetapi println membuktikan nilainya sebenarnya berubah.
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = {
                judul = it
                println("ketikan: $it")
            },
            label = { Text("Judul (variabel biasa)") },
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// ===== Langkah 2: remember + mutableStateOf =====
@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (remember)") },
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// ===== Langkah 3: tiga gaya penulisan state yang sama =====
@Composable
fun TigaGayaState() {
    // Gaya 1: paling ringkas, pakai by.
    var judul by remember { mutableStateOf("") }

    // Gaya 2: simpan objek state, ubah lewat .value.
    val lokasi = remember { mutableStateOf("") }

    // Gaya 3: destructuring, mirip React.
    val (deskripsi, setDeskripsi) = remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text("Judul: $judul")
        TextButton(onClick = { judul = "AC mati" }) { Text("Isi judul") }

        Text("Lokasi: ${lokasi.value}")
        TextButton(onClick = { lokasi.value = "GKU 2 R305" }) { Text("Isi lokasi") }

        Text("Deskripsi: $deskripsi")
        TextButton(onClick = { setDeskripsi("Proyektor tidak menyala") }) { Text("Isi deskripsi") }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = {
                judul = ""
                lokasi.value = ""
                setDeskripsi("")
            }) { Text("Kosongkan semua") }
        }
    }
}
