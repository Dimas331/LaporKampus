package com.dimas.laporkampus

import app.cash.sqldelight.db.SqlDriver
import com.dimas.laporkampus.data.DriverFactory
import com.dimas.laporkampus.data.LaporanApi
import com.dimas.laporkampus.data.PenyimpananDraf
import com.dimas.laporkampus.data.SumberLaporanOffline
import com.dimas.laporkampus.data.buatClient
import com.dimas.laporkampus.data.keLaporan
import com.dimas.laporkampus.db.LaporKampusDb
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class DemoP7Test {

    private fun bukaDb(): Pair<LaporKampusDb, SqlDriver> {
        val berkas = File("build/demo-p7.db")
        if (berkas.exists()) berkas.delete()
        val driver = DriverFactory(berkas.absolutePath).createDriver()
        return LaporKampusDb(driver) to driver
    }

    @Test
    fun demoP7() = runBlocking {
        val catatan = StringBuilder()
        val (db, driver) = bukaDb()
        val q = db.laporanQueries

        catatan.appendLine("-- simpan dua kali --")
        q.simpan(7, "AC mati", "GKU 1 R201", "AC tidak dingin", "Diproses", "Pak Joko", null, null)
        q.simpan(8, "Kursi patah", "GKU 2 R305", "", "Baru", null, null, null)
        q.semua().executeAsList().forEach { catatan.appendLine(it) }

        catatan.appendLine("-- simpan id 7 lagi (INSERT OR REPLACE) --")
        q.simpan(7, "AC mati total", "GKU 1 R201", "Sudah diperbaiki", "Selesai", null, "Filter dibersihkan", null)
        val semua = q.semua().executeAsList()
        catatan.appendLine("jumlah=${semua.size}")
        semua.forEach { catatan.appendLine(it) }
        assertEquals(2, semua.size)
        assertEquals("AC mati total", q.byId(7).executeAsOne().judul)

        catatan.appendLine("-- tipe kolom buatan SQLDelight --")
        catatan.appendLine("id=${semua.first().id::class.simpleName}, judul=${semua.first().judul::class.simpleName}, petugas=${semua.first().petugas?.let { it::class.simpleName } ?: "null"}")
        catatan.appendLine("keLaporan=${semua.first().keLaporan()}")

        catatan.appendLine("-- draf otomatis --")
        val draf = PenyimpananDraf(db)
        draf.simpan("Lampu mati", "GKU 3", "Lampu koridor")
        catatan.appendLine("ambil=${draf.ambil()}")
        draf.hapus()
        catatan.appendLine("setelah hapus=${draf.ambil()}")

        catatan.appendLine("-- urutan segarkan saat offline --")
        catatan.appendLine("data awal=${q.semua().executeAsList().size}")
        // Urutan benar: ambil server dulu. Kalau gagal, database tidak disentuh.
        val gagalAmbil = runCatching { error("mode pesawat") }
        gagalAmbil.onFailure { catatan.appendLine("benar: server gagal, database tetap ${q.semua().executeAsList().size}") }
        // Urutan dibalik: hapus dulu, baru ambil server. Saat gagal, data hilang.
        q.hapusSemua()
        catatan.appendLine("dibalik: setelah hapusSemua lalu gagal, database=${q.semua().executeAsList().size}")

        // Kembalikan data untuk uji repository offline.
        q.simpan(1, "Proyektor mati", "GKU 1", "", "Baru", null, null, null)
        val repo = SumberLaporanOffline(db, LaporanApi(buatClient()))
        catatan.appendLine("-- repository offline --")
        catatan.appendLine("semua()=${repo.semua()}")
        catatan.appendLine("pantauSemua().first()=${repo.pantauSemua().first()}")

        // Tutup lalu buka lagi berkas database yang sama.
        driver.close()
        val driver2 = DriverFactory(File("build/demo-p7.db").absolutePath).createDriver()
        val db2 = LaporKampusDb(driver2)
        catatan.appendLine("-- buka ulang berkas database --")
        catatan.appendLine("jumlah setelah reopen=${db2.laporanQueries.semua().executeAsList().size}")
        driver2.close()

        val teks = catatan.toString()
        println(teks)
        File("demo-p7-output.txt").writeText(teks)
    }
}
