package com.dimas.laporkampus.platform

// Kebutuhan ditulis di commonMain. Caranya ditulis per platform.
interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

// Versi palsu untuk pengujian: pesan hanya dicatat, tidak benar-benar dikirim.
class PemberitahuPalsu : Pemberitahu {
    private val _riwayat = mutableListOf<String>()
    val riwayat: List<String> get() = _riwayat

    override fun tampilkan(judul: String, isi: String) {
        _riwayat += "$judul: $isi"
    }
}
