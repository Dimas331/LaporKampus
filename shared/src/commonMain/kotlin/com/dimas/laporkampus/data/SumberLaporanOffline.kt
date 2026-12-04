package com.dimas.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.dimas.laporkampus.db.LaporKampusDb
import com.dimas.laporkampus.db.LaporanEntity
import com.dimas.laporkampus.model.Laporan
import com.dimas.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Database -> model aplikasi.
fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        "Ditolak" -> StatusLaporan.Ditolak(catatan.orEmpty())
        else -> StatusLaporan.Baru
    },
    deskripsi = deskripsi,
)

private fun Laporan.statusTeks(): String = when (status) {
    StatusLaporan.Baru -> "Baru"
    is StatusLaporan.Diproses -> "Diproses"
    is StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak"
}

private fun Laporan.petugasTeks(): String? =
    (status as? StatusLaporan.Diproses)?.petugas

private fun Laporan.catatanTeks(): String? = when (status) {
    is StatusLaporan.Selesai -> status.catatan
    is StatusLaporan.Ditolak -> status.alasan
    else -> null
}

// Repository offline-first: layar membaca database, jaringan cuma menyegarkan isi database.
class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi,
) : Sumber<Laporan> {

    // Flow ini memancarkan ulang setiap kali isi tabel berubah.
    override fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    override suspend fun semua(): List<Laporan> =
        db.laporanQueries.semua().executeAsList().map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        db.laporanQueries.byId(id.toLong()).executeAsOneOrNull()?.keLaporan()
            ?: throw NoSuchElementException("Laporan $id tidak ada")

    override fun pantau(id: Int): Flow<Laporan> =
        pantauSemua().map { daftar ->
            daftar.firstOrNull { it.id == id }
                ?: throw NoSuchElementException("Laporan $id tidak ada")
        }

    override suspend fun kirim(baru: Laporan): Laporan {
        val hasil = api.kirim(
            LaporanBaruDto(judul = baru.judul, body = baru.deskripsi),
        ).keLaporan()
        simpan(hasil)
        return hasil
    }

    // Ambil dulu dari server, baru tulis ke database.
    // Kalau jaringan gagal, data lama tidak tersentuh.
    override suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach { dto ->
                val laporan = dto.keLaporan()
                db.laporanQueries.simpan(
                    id = laporan.id.toLong(),
                    judul = laporan.judul,
                    lokasi = laporan.lokasi,
                    deskripsi = laporan.deskripsi,
                    status = laporan.statusTeks(),
                    petugas = laporan.petugasTeks(),
                    catatan = laporan.catatanTeks(),
                    fotoUrl = laporan.fotoUrl,
                )
            }
        }
    }

    fun simpan(laporan: Laporan) {
        db.laporanQueries.simpan(
            id = laporan.id.toLong(),
            judul = laporan.judul,
            lokasi = laporan.lokasi,
            deskripsi = laporan.deskripsi,
            status = laporan.statusTeks(),
            petugas = laporan.petugasTeks(),
            catatan = laporan.catatanTeks(),
            fotoUrl = laporan.fotoUrl,
        )
    }
}
