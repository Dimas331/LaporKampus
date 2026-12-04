package com.dimas.laporkampus.ui.latihan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dimas.laporkampus.ui.FormLaporanRemember
import com.dimas.laporkampus.ui.FormLaporanVariabelBiasa
import com.dimas.laporkampus.ui.TigaGayaState

private enum class MenuLatihan { Counter, Registrasi, Todo, DemoState }

@Composable
fun LatihanScreen(onKembali: () -> Unit = {}) {
    var menu by remember { mutableStateOf(MenuLatihan.Counter) }

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            TextButton(onClick = onKembali) { Text("Kembali") }
            Text("Latihan P4", fontSize = 20.sp, modifier = Modifier.padding(top = 12.dp))
        }
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            TextButton(onClick = { menu = MenuLatihan.Counter }) { Text("1. Counter") }
            TextButton(onClick = { menu = MenuLatihan.Registrasi }) { Text("2. Form") }
            TextButton(onClick = { menu = MenuLatihan.Todo }) { Text("3. Todo") }
            TextButton(onClick = { menu = MenuLatihan.DemoState }) { Text("Demo") }
        }

        Column(Modifier.verticalScroll(rememberScrollState())) {
            when (menu) {
                MenuLatihan.Counter -> Handson1Counter()
                MenuLatihan.Registrasi -> Handson2RegistrationForm()
                MenuLatihan.Todo -> Handson3TodoApp()
                MenuLatihan.DemoState -> DemoStateScreen()
            }
        }
    }
}

@Composable
private fun DemoStateScreen() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Langkah 1: variabel biasa (sengaja salah)", fontSize = 16.sp)
        FormLaporanVariabelBiasa()
        Text("Langkah 2: remember + mutableStateOf", fontSize = 16.sp)
        FormLaporanRemember()
        Text("Langkah 3: tiga gaya penulisan state", fontSize = 16.sp)
        TigaGayaState()
    }
}
