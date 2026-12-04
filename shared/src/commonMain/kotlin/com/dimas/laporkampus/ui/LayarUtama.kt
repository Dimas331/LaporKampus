package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan

@Composable
fun LayarUtama(semua: List<Laporan>) {
    val terbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Modul 5 */ }) {
                Text(
                    text = "+",
                    fontSize = 24.sp,
                    modifier = Modifier.semantics { contentDescription = "Buat laporan baru" },
                )
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            Text(
                text = "${terbaru.size} laporan aktif",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
            DaftarLaporan(terbaru, onPilih = {})
        }
    }
}
