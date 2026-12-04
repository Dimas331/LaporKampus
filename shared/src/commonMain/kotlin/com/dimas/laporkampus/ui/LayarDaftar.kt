package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.model.Laporan

// Coba ganti arrangement-nya:
// Arrangement.spacedBy(12.dp), Arrangement.SpaceBetween, atau Arrangement.Center
@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    arrangement: Arrangement.Vertical = Arrangement.spacedBy(12.dp),
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = arrangement,
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { KartuLaporan(it) }
    }
}
