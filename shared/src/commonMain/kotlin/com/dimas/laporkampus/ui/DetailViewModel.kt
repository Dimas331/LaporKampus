package com.dimas.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dimas.laporkampus.data.Sumber
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import com.dimas.laporkampus.platform.Pemberitahu
import com.dimas.laporkampus.platform.PemberitahuPalsu
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// Layar detail cuma menerima id, lalu memuat datanya sendiri.
// Kalau status berubah di sumber, layar detail ikut berubah.
class DetailViewModel(
    id: Int,
    sumber: Sumber<Laporan>,
    private val pemberitahu: Pemberitahu = PemberitahuPalsu(),
) : ViewModel() {
    val uiState = sumber.pantau(id)
        .map<Laporan, DetailUiState> { DetailUiState.Ada(it) }
        .catch { emit(DetailUiState.TidakDitemukan) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat,
        )

    private var statusTerakhir: StatusLaporan? = null

    init {
        // Notifikasi lokal: aplikasi sendiri yang memberi kabar saat status
        // berubah menjadi Diproses. Kalau izin ditolak, layar detail tetap jalan.
        viewModelScope.launch {
            uiState.collect { state ->
                if (state is DetailUiState.Ada) {
                    val status = state.laporan.status
                    if (status is StatusLaporan.Diproses &&
                        statusTerakhir !is StatusLaporan.Diproses
                    ) {
                        pemberitahu.tampilkan(
                            "Laporan #${state.laporan.id}",
                            "Status berubah: Diproses oleh ${status.petugas}",
                        )
                    }
                    statusTerakhir = status
                }
            }
        }
    }
}
