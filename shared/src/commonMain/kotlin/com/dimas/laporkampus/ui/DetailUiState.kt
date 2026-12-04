package com.dimas.laporkampus.ui

import com.dimas.laporkampus.model.Laporan

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data object TidakDitemukan : DetailUiState
}
