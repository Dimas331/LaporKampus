package com.dimas.laporkampus.data

import com.dimas.laporkampus.contohLaporan
import com.dimas.laporkampus.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Satu sumber kebenaran untuk daftar laporan.
// Form menulis ke sini, layar daftar membaca dari sini.
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan())
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String = "") {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            lama + Laporan(
                id = idBaru,
                judul = judul,
                lokasi = lokasi,
                fotoUrl = null,
                deskripsi = deskripsi,
            )
        }
    }

    fun kosongkan() {
        _daftar.value = emptyList()
    }
}
