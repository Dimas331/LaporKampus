package com.dimas.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dimas.laporkampus.data.DriverFactory
import com.dimas.laporkampus.db.LaporKampusDb
import com.dimas.laporkampus.platform.AndroidAppContext
import com.dimas.laporkampus.platform.PemberitahuAndroid
import com.dimas.laporkampus.platform.PenyediaLokasiAndroid
import com.dimas.laporkampus.platform.buatKanalNotifikasi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Driver dan implementasi platform dibuat sekali di titik masuk.
        val db = LaporKampusDb(DriverFactory(applicationContext).createDriver())
        AndroidAppContext.context = applicationContext
        buatKanalNotifikasi(applicationContext)

        setContent {
            App(
                db = db,
                pemberitahu = PemberitahuAndroid(applicationContext),
                penyediaLokasi = PenyediaLokasiAndroid(applicationContext),
            )
        }
    }
}
