package com.dimas.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val foto: ByteArray? = null,
    val izinFotoDitolak: Boolean = false,
    val pesanInfo: String? = null,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
    val terkirim: Boolean = false,
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
            lokasi.isNotBlank() &&
            !sedangMengirim

    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }
}
