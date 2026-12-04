package com.dimas.laporkampus

import com.dimas.laporkampus.data.PenyimpananLaporan
import com.dimas.laporkampus.ui.FormLaporanUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DemoP4Test {

    @Test
    fun demoStateFlowDanAturanKirim() = runBlocking {
        val catatan = StringBuilder()

        // ===== Langkah 9: contoh StateFlow, urutan asli =====
        catatan.appendLine("-- StateFlow urutan asli --")
        val state = MutableStateFlow("")
        val ui = launch {
            state.collect { catatan.appendLine("UI menggambar: '$it'") }
        }
        delay(100); state.value = "AC"
        delay(100); state.value = "AC"      // nilai sama, tidak dipancarkan ulang
        delay(100); state.value = "AC mati"
        delay(100); ui.cancel()

        // ===== Bagian 3 no.3: urutan diubah =====
        catatan.appendLine("-- StateFlow urutan diubah --")
        val state2 = MutableStateFlow("")
        val ui2 = launch {
            state2.collect { catatan.appendLine("UI menggambar: '$it'") }
        }
        delay(100); state2.value = "AC"
        delay(100); state2.value = "AC mati"
        delay(100); state2.value = "AC"     // kembali ke nilai lama, tetap dianggap beda dari nilai terakhir
        delay(100); ui2.cancel()

        // ===== Bagian 3 no.2: aturan judul minimal 3 huruf =====
        val kosong = FormLaporanUiState()
        val duaHuruf = FormLaporanUiState(judul = "AC", lokasi = "GKU 2 R305")
        val valid = FormLaporanUiState(judul = "AC mati", lokasi = "GKU 2 R305")
        catatan.appendLine("-- Aturan bisaKirim --")
        catatan.appendLine("kosong: bisaKirim=${kosong.bisaKirim}, galat=${kosong.galatJudul}")
        catatan.appendLine("judul 'AC': bisaKirim=${duaHuruf.bisaKirim}, galat=${duaHuruf.galatJudul}")
        catatan.appendLine("judul 'AC mati': bisaKirim=${valid.bisaKirim}, galat=${valid.galatJudul}")

        assertFalse(kosong.bisaKirim)
        assertFalse(duaHuruf.bisaKirim)
        assertEquals("Judul minimal 3 huruf", duaHuruf.galatJudul)
        assertTrue(valid.bisaKirim)

        // ===== Bagian 3 no.4: form menambah ke penyimpanan =====
        val sebelum = PenyimpananLaporan.daftar.value.size
        PenyimpananLaporan.tambah("AC mati", "GKU 2 R305", "Proyektor tidak menyala")
        val sesudah = PenyimpananLaporan.daftar.value
        catatan.appendLine("-- PenyimpananLaporan --")
        catatan.appendLine("sebelum=$sebelum, sesudah=${sesudah.size}")
        catatan.appendLine("terakhir=${sesudah.last()}")
        assertEquals(sebelum + 1, sesudah.size)
        assertEquals("AC mati", sesudah.last().judul)

        val teks = catatan.toString()
        println(teks)
        File("demo-p4-output.txt").writeText(teks)
    }
}
