package com.dimas.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun TombolAksi(onKlik: () -> Unit = {}) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKlik) { Text("Kirim") }
        OutlinedButton(onClick = onKlik) { Text("Simpan draf") }
        TextButton(onClick = onKlik) { Text("Batal") }
    }
}
