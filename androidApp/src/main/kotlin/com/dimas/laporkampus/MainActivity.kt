package com.dimas.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dimas.laporkampus.data.DriverFactory
import com.dimas.laporkampus.db.LaporKampusDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Driver dibuat sekali di level aplikasi, sama seperti HttpClient.
        val db = LaporKampusDb(DriverFactory(applicationContext).createDriver())

        setContent {
            App(db)
        }
    }
}
