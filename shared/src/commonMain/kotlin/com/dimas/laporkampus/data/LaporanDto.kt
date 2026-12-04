package com.dimas.laporkampus.data

import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// DTO = bentuk data persis seperti yang dikirim API.
// Kita pakai https://jsonplaceholder.typicode.com/posts, yang JSON-nya:
// { "userId": 1, "id": 1, "title": "...", "body": "..." }
// Field body sengaja tidak dideklarasikan, jadi bisa dipakai untuk menguji
// SerializationException saat ignoreUnknownKeys dimatikan.
@Serializable
data class LaporanDto(
    val id: Int = 0,
    @SerialName("userId") val userId: Int = 1,
    @SerialName("title") val judul: String = "",
    val status: String = "Baru",
    val petugas: String? = null,
    val catatan: String? = null,
)

@Serializable
data class LaporanBaruDto(
    @SerialName("userId") val userId: Int = 1,
    @SerialName("title") val judul: String,
    @SerialName("body") val body: String = "",
)

// Penerjemah dari bentuk server ke model aplikasi.
fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = "Pengguna #$userId",
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        "Ditolak" -> StatusLaporan.Ditolak(catatan.orEmpty())
        else -> StatusLaporan.Baru
    },
    deskripsi = catatan.orEmpty(),
)
