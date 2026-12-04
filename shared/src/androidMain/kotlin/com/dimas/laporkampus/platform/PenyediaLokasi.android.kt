package com.dimas.laporkampus.platform

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.core.content.ContextCompat

class PenyediaLokasiAndroid(private val context: Context) : PenyediaLokasi {
    override suspend fun sekarang(): Koordinat? {
        val halus = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        val kasar = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        // null dipakai untuk izin ditolak dan lokasi belum didapat.
        if (!halus && !kasar) return null

        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return null
        return try {
            val lokasi = lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
                ?: lm.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                ?: return null
            Koordinat(lokasi.latitude, lokasi.longitude)
        } catch (_: SecurityException) {
            null
        }
    }
}
