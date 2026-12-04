package com.dimas.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// Bukti urutan modifier:
// A = padding dulu, background belakangan -> padding di luar warna
// B = background dulu, padding belakangan -> padding di dalam warna
@Composable
fun KotakPadding() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "A",
            modifier = Modifier
                .padding(16.dp)
                .background(Color.Yellow)
                .padding(8.dp),
        )
        Text(
            text = "B",
            modifier = Modifier
                .background(Color.Yellow)
                .padding(16.dp),
        )
    }
}
