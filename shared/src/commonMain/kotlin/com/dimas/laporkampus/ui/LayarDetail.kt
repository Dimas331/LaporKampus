package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.model.label

@Composable
fun LayarDetail(state: DetailUiState, kembali: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = kembali) { Text("Kembali") }
            Text("Detail Laporan", fontSize = 20.sp)
        }

        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan")
            is DetailUiState.Ada -> {
                val laporan = state.laporan
                Text(laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(laporan.lokasi, color = Color.Gray)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    LabelStatus(laporan.status)
                    Text(laporan.status.label())
                }
                Text("Laporan #${laporan.id}", color = Color.Gray)
                if (laporan.deskripsi.isNotBlank()) {
                    Text(laporan.deskripsi)
                }
            }
        }
    }
}
