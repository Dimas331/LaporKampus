package com.dimas.laporkampus.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dimas.laporkampus.ui.KolomTeks

@Composable
fun ProfileScreen(
    vm: ProfileViewModel = viewModel { ProfileViewModel() },
    onKembali: () -> Unit = {},
) {
    val state by vm.uiState.collectAsState()

    // Tema ikut state di ViewModel, jadi pilihan mode gelap bertahan saat layar dibuat ulang.
    MaterialTheme(
        colorScheme = if (state.modeGelap) darkColorScheme() else lightColorScheme(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onKembali) { Text("Kembali") }
                Text("Profil", fontSize = 24.sp)
            }

            Card(Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(MaterialTheme.colorScheme.primary, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = state.nama.take(1).uppercase(),
                            color = MaterialTheme.colorScheme.onPrimary,
                            fontSize = 32.sp,
                        )
                    }
                    Text(state.nama, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("NIM ${state.nim}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(state.bio, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            if (state.sedangEdit) {
                // State hoisting: nilai turun, event naik, semua lewat ViewModel.
                KolomTeks("Nama", state.drafNama, vm::ubahDrafNama)
                KolomTeks("Bio", state.drafBio, vm::ubahDrafBio, singleLine = false)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = vm::simpan, enabled = state.bisaSimpan) { Text("Simpan") }
                    OutlinedButton(onClick = vm::batal) { Text("Batal") }
                }
            } else {
                Button(onClick = vm::mulaiEdit) { Text("Edit profil") }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Mode gelap", modifier = Modifier.weight(1f))
                Switch(checked = state.modeGelap, onCheckedChange = { vm.toggleModeGelap() })
            }
        }
    }
}
