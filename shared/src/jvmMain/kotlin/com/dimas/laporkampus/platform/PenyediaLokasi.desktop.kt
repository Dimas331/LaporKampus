package com.dimas.laporkampus.platform

// Desktop tidak punya GPS: form meminta pengguna memilih gedung dari daftar.
class PenyediaLokasiDesktop : PenyediaLokasi {
    override suspend fun sekarang(): Koordinat? = null
}

actual fun getar() {
    println("[Getar] Desktop tidak mendukung getar")
}
