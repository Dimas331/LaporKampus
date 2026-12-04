package com.dimas.laporkampus.data

import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T

    // Default: sumber yang belum offline tetap bisa dipakai layar daftar.
    fun pantauSemua(): Flow<List<T>> = flow { emit(semua()) }
    suspend fun segarkan() = Unit
}

fun contohLaporan(id: Int) = Laporan(id, "Proyektor mati", "GKU 1 R201", null)

class SumberLaporanPalsu : Sumber<Laporan> {
    private val daftar = MutableStateFlow((1..3).map { contohLaporan(it) })

    override suspend fun semua(): List<Laporan> {
        delay(500)
        return daftar.value
    }

    private fun cari(id: Int) =
        daftar.value.firstOrNull { it.id == id } ?: contohLaporan(id)

    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return cari(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val awal = cari(id)
        emit(awal)
        delay(1000)
        emit(awal.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(1000)
        emit(awal.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }

    override suspend fun kirim(baru: Laporan): Laporan {
        val tersimpan = baru.copy(id = (daftar.value.maxOfOrNull { it.id } ?: 0) + 1)
        daftar.update { it + tersimpan }
        return tersimpan
    }
}
