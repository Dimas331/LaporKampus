package com.dimas.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dimas.laporkampus.data.PenyimpananDraf
import com.dimas.laporkampus.data.Sumber
import com.dimas.laporkampus.data.pesanUntuk
import com.dimas.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

fun FormLaporanUiState.keLaporan() = Laporan(
    id = 0,
    judul = judul.trim(),
    lokasi = lokasi.trim(),
    fotoUrl = null,
    deskripsi = deskripsi.trim(),
)

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val draf: PenyimpananDraf? = null,
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // Draf lama dibaca saat form dibuka lagi.
        draf?.ambil()?.let { d ->
            _uiState.value = FormLaporanUiState(
                judul = d.judul,
                lokasi = d.lokasi,
                deskripsi = d.deskripsi,
            )
        }

        // Setiap perubahan disimpan otomatis, ditahan 500 ms supaya
        // database tidak ditulis di setiap huruf.
        if (draf != null) {
            viewModelScope.launch {
                _uiState.debounce(500).collect { state ->
                    if (state.terkirim) return@collect
                    if (state.judul.isBlank() && state.lokasi.isBlank() && state.deskripsi.isBlank()) {
                        draf.hapus()
                    } else {
                        draf.simpan(state.judul, state.lokasi, state.deskripsi)
                    }
                }
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), pesan = null, terkirim = false) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, pesan = null, terkirim = false) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks, pesan = null, terkirim = false) }

    fun kirim() {
        val state = _uiState.value
        if (!state.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = state.copy(sedangMengirim = true, pesan = null, terkirim = false)
            _uiState.value = try {
                sumber.kirim(state.keLaporan())
                draf?.hapus()
                FormLaporanUiState(pesan = "Laporan terkirim", terkirim = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Isi form dibiarkan dan draf tetap tersimpan.
                state.copy(pesan = pesanUntuk(e), sedangMengirim = false)
            }
        }
    }

    fun kosongkan() {
        _uiState.value = FormLaporanUiState()
        draf?.hapus()
    }
}
