package com.dimas.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dimas.laporkampus.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    // Private: hanya ViewModel yang boleh mengubah.
    private val _uiState = MutableStateFlow(FormLaporanUiState())

    // Publik: layar hanya boleh membaca.
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, pesan = null) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800) // Modul 6: diganti panggilan server
            val state = _uiState.value
            PenyimpananLaporan.tambah(
                judul = state.judul.trim(),
                lokasi = state.lokasi.trim(),
                deskripsi = state.deskripsi.trim(),
            )
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
    }
}
