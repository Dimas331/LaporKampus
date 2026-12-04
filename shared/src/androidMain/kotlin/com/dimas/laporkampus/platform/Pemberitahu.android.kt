package com.dimas.laporkampus.platform

import android.content.Context
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

const val KANAL_STATUS = "status"

// Channel dibuat sekali saat aplikasi mulai.
fun buatKanalNotifikasi(context: Context) {
    val kanal = NotificationChannelCompat.Builder(
        KANAL_STATUS,
        NotificationManagerCompat.IMPORTANCE_DEFAULT,
    )
        .setName("Status laporan")
        .setDescription("Kabar saat status laporan berubah")
        .build()
    NotificationManagerCompat.from(context).createNotificationChannel(kanal)
}

class PemberitahuAndroid(private val context: Context) : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        val nm = NotificationManagerCompat.from(context)
        // Kalau izin belum diberikan, berhenti tanpa crash.
        if (!nm.areNotificationsEnabled()) return
        val notif = NotificationCompat.Builder(context, KANAL_STATUS)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(judul)
            .setContentText(isi)
            .setAutoCancel(true)
            .build()
        try {
            nm.notify(judul.hashCode(), notif)
        } catch (_: SecurityException) {
            // Izin dicabut di tengah jalan; status tetap bisa dilihat di layar detail.
        }
    }
}
