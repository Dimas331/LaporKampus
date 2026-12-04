package com.dimas.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dimas.laporkampus.data.Sumber
import com.dimas.laporkampus.data.pesanUntuk
import com.dimas.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

// Offline-first: daftar selalu dari database. Jaringan cuma menyegarkan isinya.
class DaftarViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {
    private val _laporan = MutableStateFlow<List<Laporan>>(emptyList())
    val laporan = _laporan.asStateFlow()

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan = _pesan.asStateFlow()

    private val _memuat = MutableStateFlow(true)
    val memuat = _memuat.asStateFlow()

    init {
        viewModelScope.launch {
            sumber.pantauSemua()
                .catch { e ->
                    if (_laporan.value.isEmpty()) _pesan.value = pesanUntuk(e)
                }
                .collect { data ->
                    _laporan.value = data
                    _memuat.value = false
                }
        }
        segarkan()
    }

    fun segarkan() {
        viewModelScope.launch {
            if (_laporan.value.isEmpty()) _memuat.value = true
            _pesan.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (_laporan.value.isEmpty()) {
                    pesanUntuk(e)
                } else {
                    "Offline. Menampilkan data terakhir."
                }
            }
            _memuat.value = false
        }
    }

    // Nama lama tetap dipakai layar supaya tidak perlu diubah.
    fun muat() = segarkan()
}
