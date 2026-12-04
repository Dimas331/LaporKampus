package com.dimas.laporkampus.platform

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview(),
    ) { bitmap ->
        hasil(
            bitmap?.let { b ->
                val keluar = ByteArrayOutputStream()
                b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
                keluar.toByteArray()
            },
        )
    }
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { boleh ->
        if (boleh) kamera.launch(null) else hasil(null)
    }
    return { izin.launch(Manifest.permission.CAMERA) }
}

@Composable
actual fun rememberBukaPengaturan(): (() -> Unit)? {
    val context = LocalContext.current
    return {
        val intent = android.content.Intent(
            android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            android.net.Uri.fromParts("package", context.packageName, null),
        )
        context.startActivity(intent)
    }
}

@Composable
actual fun rememberIzinLokasi(saatDiberi: () -> Unit): () -> Unit {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) {
        // Tetap panggil supaya form bisa menampilkan pilihan manual saat ditolak.
        saatDiberi()
    }
    val context = LocalContext.current
    return {
        val sudah = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        if (sudah) {
            saatDiberi()
        } else {
            launcher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION,
                ),
            )
        }
    }
}

@Composable
actual fun rememberIzinNotifikasi(): () -> Unit {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { }
    return {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            val sudah = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) == PackageManager.PERMISSION_GRANTED
            if (!sudah) launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}
