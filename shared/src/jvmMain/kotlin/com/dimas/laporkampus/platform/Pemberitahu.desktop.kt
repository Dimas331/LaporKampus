package com.dimas.laporkampus.platform

// Desktop sengaja sederhana: cetak ke konsol supaya alurnya tetap bisa diuji.
class PemberitahuDesktop : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        println("[Notifikasi] $judul: $isi")
    }
}
