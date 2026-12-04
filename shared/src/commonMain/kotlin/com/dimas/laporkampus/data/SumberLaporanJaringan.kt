package com.dimas.laporkampus.data

import com.dimas.laporkampus.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Repository: layar dan ViewModel cuma kenal Sumber, nggak peduli
// datanya dari server atau dari memori.
class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun semua(): List<Laporan> =
        api.semua().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        api.ambil(id).keLaporan()

    override fun pantau(id: Int): Flow<Laporan> = flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(LaporanBaruDto(judul = baru.judul, body = baru.deskripsi)).keLaporan()
}
