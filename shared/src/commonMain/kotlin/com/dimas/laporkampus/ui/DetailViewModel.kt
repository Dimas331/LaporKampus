package com.dimas.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dimas.laporkampus.data.Sumber
import com.dimas.laporkampus.model.Laporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

// Layar detail cuma menerima id, lalu memuat datanya sendiri.
// Kalau status berubah di sumber, layar detail ikut berubah.
class DetailViewModel(
    id: Int,
    sumber: Sumber<Laporan>,
) : ViewModel() {
    val uiState = sumber.pantau(id)
        .map<Laporan, DetailUiState> { DetailUiState.Ada(it) }
        .catch { emit(DetailUiState.TidakDitemukan) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat,
        )
}
