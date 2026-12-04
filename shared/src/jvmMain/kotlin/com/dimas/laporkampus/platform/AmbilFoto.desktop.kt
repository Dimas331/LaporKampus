package com.dimas.laporkampus.platform

import androidx.compose.runtime.Composable
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

// Desktop tidak punya kamera bawaan: pengguna memilih berkas foto.
@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit = {
    val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD)
    dialog.isVisible = true
    val berkas = dialog.file?.let { File(dialog.directory, it) }
    hasil(berkas?.readBytes())
}

@Composable
actual fun rememberBukaPengaturan(): (() -> Unit)? = null

@Composable
actual fun rememberIzinLokasi(saatDiberi: () -> Unit): () -> Unit = saatDiberi

@Composable
actual fun rememberIzinNotifikasi(): () -> Unit = {}
