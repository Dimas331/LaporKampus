package com.dimas.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Penanda lokasi. contentDescription dibacakan untuk pengguna pembaca layar.
        Box(
            modifier = Modifier
                .padding(end = 8.dp)
                .size(12.dp)
                .clip(CircleShape)
                .background(Color(0xFF8C1515))
                .semantics { contentDescription = "Lokasi laporan" },
        )
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f),
        )
        Text(
            text = waktu,
            color = Color.Gray,
            modifier = Modifier.weight(1f),
        )
    }
}
