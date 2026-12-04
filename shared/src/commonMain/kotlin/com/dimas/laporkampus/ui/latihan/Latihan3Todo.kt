package com.dimas.laporkampus.ui.latihan

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dimas.laporkampus.ui.KolomTeks
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Todo(
    val id: Int,
    val teks: String,
    val selesai: Boolean = false,
)

data class TodoUiState(
    val daftar: List<Todo> = listOf(
        Todo(1, "Baca Modul 4"),
        Todo(2, "Kerjakan latihan state"),
    ),
    val teksBaru: String = "",
)

class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahTeksBaru(teks: String) = _uiState.update { it.copy(teksBaru = teks) }

    fun tambah() {
        val teks = _uiState.value.teksBaru.trim()
        if (teks.isEmpty()) return
        _uiState.update { state ->
            val idBaru = (state.daftar.maxOfOrNull { it.id } ?: 0) + 1
            state.copy(
                daftar = state.daftar + Todo(idBaru, teks),
                teksBaru = "",
            )
        }
    }

    fun centang(id: Int) = _uiState.update { state ->
        state.copy(
            daftar = state.daftar.map {
                if (it.id == id) it.copy(selesai = !it.selesai) else it
            },
        )
    }
}

// Latihan 3: MVVM dengan StateFlow. UI hanya membaca state dan memanggil ViewModel.
@Composable
fun Handson3TodoApp(vm: TodoViewModel = viewModel { TodoViewModel() }) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            KolomTeks(
                label = "Todo baru",
                value = state.teksBaru,
                onValueChange = vm::ubahTeksBaru,
                modifier = Modifier.weight(1f),
            )
            Button(onClick = vm::tambah, enabled = state.teksBaru.isNotBlank()) {
                Text("Tambah")
            }
        }

        state.daftar.forEach { todo ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { vm.centang(todo.id) }
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(checked = todo.selesai, onCheckedChange = { vm.centang(todo.id) })
                Text(
                    text = todo.teks,
                    textDecoration = if (todo.selesai) TextDecoration.LineThrough else null,
                )
            }
        }
    }
}
