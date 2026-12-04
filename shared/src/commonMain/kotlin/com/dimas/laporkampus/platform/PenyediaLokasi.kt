package com.dimas.laporkampus.platform

import kotlin.math.pow

data class Koordinat(val lat: Double, val lon: Double)

interface PenyediaLokasi {
    // null kalau izin ditolak atau lokasi belum didapat.
    suspend fun sekarang(): Koordinat?
}

// Versi palsu: selalu mengembalikan koordinat tetap, jadi bisa diuji tanpa GPS.
class PenyediaLokasiPalsu(private val koordinat: Koordinat? = null) : PenyediaLokasi {
    override suspend fun sekarang(): Koordinat? = koordinat
}

// Titik tengah tiap gedung kampus ITERA (contoh, bukan hasil survei).
val GEDUNG_ITERA: Map<String, Koordinat> = mapOf(
    "GKU 1" to Koordinat(-5.3582, 105.3145),
    "GKU 2" to Koordinat(-5.3588, 105.3152),
    "GKU 3" to Koordinat(-5.3594, 105.3138),
    "Labtek 1" to Koordinat(-5.3576, 105.3131),
    "Perpustakaan" to Koordinat(-5.3590, 105.3140),
)

// Selisih kuadrat sudah cukup untuk membandingkan jarak di area kampus.
// Hasilnya nama gedung, bukan jarak dalam meter.
fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
