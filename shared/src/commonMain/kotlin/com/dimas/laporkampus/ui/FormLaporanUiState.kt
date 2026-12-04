package com.dimas.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
) {
    // Dihitung, bukan disimpan. Jadi mustahil tombol aktif saat isian belum valid.
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
            lokasi.isNotBlank() &&
            !sedangMengirim

    // Pesan galat hanya muncul kalau pengguna sudah mulai mengetik tapi judulnya kurang.
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }
}
