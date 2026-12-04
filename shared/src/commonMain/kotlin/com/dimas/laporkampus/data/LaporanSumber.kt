package com.dimas.laporkampus.data

import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000) // pura-pura menunggu server
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500) // tugas: diubah dari 800 menjadi 1500
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(1500)
    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(2000)
    emit(StatusLaporan.Selesai("Lampu proyektor diganti"))
}

suspend fun muatDetail(id: Int): Laporan =
    withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }
