package com.dimas.laporkampus.platform

import androidx.compose.runtime.Composable

// Peluncur kamera harus dibuat di dalam composable, jadi expect-nya juga composable.
// Hasilnya ByteArray karena Bitmap hanya ada di Android dan UIImage hanya ada di iOS.
@Composable
expect fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit

// Membuka halaman pengaturan aplikasi. null di platform tanpa pengaturan seperti desktop.
@Composable
expect fun rememberBukaPengaturan(): (() -> Unit)?

// Meminta izin lokasi. Di desktop tidak ada izin, jadi langsung memanggil saatDiberi.
@Composable
expect fun rememberIzinLokasi(saatDiberi: () -> Unit): () -> Unit

// Meminta izin notifikasi. Di desktop tidak ada izin, jadi tidak melakukan apa-apa.
@Composable
expect fun rememberIzinNotifikasi(): () -> Unit

// Getar: contoh kecil expect dan actual dari hands-on.
expect fun getar()
