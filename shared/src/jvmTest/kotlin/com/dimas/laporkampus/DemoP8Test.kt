package com.dimas.laporkampus

import com.dimas.laporkampus.platform.GEDUNG_ITERA
import com.dimas.laporkampus.platform.Koordinat
import com.dimas.laporkampus.platform.PemberitahuPalsu
import com.dimas.laporkampus.platform.PenyediaLokasiPalsu
import com.dimas.laporkampus.platform.gedungTerdekat
import com.dimas.laporkampus.platform.getar
import kotlinx.coroutines.runBlocking
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class DemoP8Test {

    @Test
    fun demoP8() = runBlocking {
        val catatan = StringBuilder()

        // Contoh dari modul: hasilnya harus GKU 2.
        val contoh = mapOf(
            "GKU 1" to Koordinat(1.0, 1.0),
            "GKU 2" to Koordinat(1.0, 3.0),
            "Labtek 1" to Koordinat(4.0, 1.0),
        )
        val hasil = gedungTerdekat(Koordinat(1.2, 2.4), contoh)
        catatan.appendLine("-- gedungTerdekat contoh modul --")
        catatan.appendLine("posisi=(1.2, 2.4) -> $hasil")
        assertEquals("GKU 2", hasil)

        // Perhitungan yang sama dipakai data kampus.
        val posisiKampus = Koordinat(-5.3587, 105.3151)
        catatan.appendLine("-- gedungTerdekat data kampus --")
        catatan.appendLine("posisi=$posisiKampus -> ${gedungTerdekat(posisiKampus, GEDUNG_ITERA)}")

        // Versi palsu: bisa diuji tanpa GPS dan tanpa izin.
        val lokasiPalsu = PenyediaLokasiPalsu(Koordinat(-5.3587, 105.3151))
        val posisi = lokasiPalsu.sekarang()
        catatan.appendLine("-- penyedia lokasi palsu --")
        catatan.appendLine("sekarang()=$posisi")
        catatan.appendLine("otomatis=${posisi?.let { gedungTerdekat(it, GEDUNG_ITERA) }}")
        assertEquals("GKU 2", posisi?.let { gedungTerdekat(it, GEDUNG_ITERA) })

        // Pemberitahu palsu mencatat pesan, tidak mengirim notifikasi sungguhan.
        val pemberitahu = PemberitahuPalsu()
        pemberitahu.tampilkan("Laporan #7", "Status berubah: Diproses oleh Pak Joko")
        pemberitahu.tampilkan("Laporan #7", "Status berubah: Selesai")
        catatan.appendLine("-- pemberitahu palsu --")
        pemberitahu.riwayat.forEach { catatan.appendLine(it) }
        assertEquals(2, pemberitahu.riwayat.size)

        // Getar: di desktop hanya mencetak ke konsol.
        catatan.appendLine("-- getar --")
        getar()
        catatan.appendLine("getar() dipanggil")

        val teks = catatan.toString()
        println(teks)
        File("demo-p8-output.txt").writeText(teks)
    }
}
