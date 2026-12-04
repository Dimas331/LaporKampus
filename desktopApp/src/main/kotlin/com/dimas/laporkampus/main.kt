package com.dimas.laporkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.dimas.laporkampus.data.DriverFactory
import com.dimas.laporkampus.db.LaporKampusDb
import com.dimas.laporkampus.platform.PemberitahuDesktop
import com.dimas.laporkampus.platform.PenyediaLokasiDesktop

fun main() {
    // Berkas database di folder kerja, supaya data bertahan setelah aplikasi ditutup.
    val db = LaporKampusDb(DriverFactory("laporkampus.db").createDriver())

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "LaporKampus",
        ) {
            App(
                db = db,
                pemberitahu = PemberitahuDesktop(),
                penyediaLokasi = PenyediaLokasiDesktop(),
            )
        }
    }
}
