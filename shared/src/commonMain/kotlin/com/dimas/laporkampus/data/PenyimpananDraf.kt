package com.dimas.laporkampus.data

import com.dimas.laporkampus.db.Draf
import com.dimas.laporkampus.db.LaporKampusDb

// Pembungkus tabel Draf supaya ViewModel tidak langsung memegang database.
class PenyimpananDraf(private val db: LaporKampusDb) {
    fun ambil(): Draf? = db.drafQueries.ambilDraf().executeAsOneOrNull()

    fun simpan(judul: String, lokasi: String, deskripsi: String) {
        db.drafQueries.simpanDraf(judul = judul, lokasi = lokasi, deskripsi = deskripsi)
    }

    fun hapus() {
        db.drafQueries.hapusDraf()
    }
}
