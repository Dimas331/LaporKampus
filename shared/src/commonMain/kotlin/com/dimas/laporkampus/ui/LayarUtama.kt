package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan

@Composable
fun LayarUtama(
    semua: List<Laporan>,
    onTambah: () -> Unit = {},
    onPilih: (Laporan) -> Unit = {},
    onProfil: () -> Unit = {},
    onLatihan: () -> Unit = {},
) {
    val terbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Text(
                    text = "+",
                    fontSize = 24.sp,
                    modifier = Modifier.semantics { contentDescription = "Buat laporan baru" },
                )
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.weight(1f))
                TextButton(onClick = onProfil) { Text("Profil") }
                TextButton(onClick = onLatihan) { Text("Latihan") }
            }
            Text(
                text = "${terbaru.size} laporan aktif",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
            DaftarLaporan(terbaru, onPilih = onPilih)
        }
    }
}
