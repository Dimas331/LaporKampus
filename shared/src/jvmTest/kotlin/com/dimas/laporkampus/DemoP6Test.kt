package com.dimas.laporkampus

import com.dimas.laporkampus.data.LaporanApi
import com.dimas.laporkampus.data.LaporanBaruDto
import com.dimas.laporkampus.data.LaporanDto
import com.dimas.laporkampus.data.artiStatus
import com.dimas.laporkampus.data.buatClient
import com.dimas.laporkampus.data.keLaporan
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class DemoP6Test {

    @Test
    fun demoP6() = runBlocking {
        val catatan = StringBuilder()

        catatan.appendLine("-- artiStatus --")
        listOf(200, 201, 301, 404, 500).forEach {
            catatan.appendLine("$it -> ${artiStatus(it)}")
        }
        assertEquals("Dialihkan ke alamat lain", artiStatus(301))

        // JSON dari jsonplaceholder /posts. Kunci body tidak ada di DTO.
        val json = """{"userId":1,"id":1,"title":"AC mati","body":"Proyektor tidak menyala"}"""
        catatan.appendLine("-- ignoreUnknownKeys --")

        val tanpaIgnore = runCatching {
            Json { ignoreUnknownKeys = false }.decodeFromString<LaporanDto>(json)
        }
        catatan.appendLine(
            "mati: " + (tanpaIgnore.exceptionOrNull()?.let {
                it::class.simpleName + ": " + it.message?.lineSequence()?.first()
            } ?: "tidak error"),
        )

        val denganIgnore = Json { ignoreUnknownKeys = true }.decodeFromString<LaporanDto>(json)
        catatan.appendLine("hidup: $denganIgnore")
        catatan.appendLine("keLaporan: ${denganIgnore.keLaporan()}")

        // Panggilan jaringan sungguhan.
        val api = LaporanApi(buatClient())
        catatan.appendLine("-- GET semua --")
        val semua = runCatching { api.semua() }
        semua.onSuccess {
            catatan.appendLine("jumlah=${it.size}, pertama=${it.first()}")
        }.onFailure {
            catatan.appendLine("gagal: ${it::class.simpleName}: ${it.message}")
        }

        catatan.appendLine("-- GET satu (id 1) --")
        runCatching { api.ambil(1) }
            .onSuccess { catatan.appendLine("hasil=$it") }
            .onFailure { catatan.appendLine("gagal: ${it.message}") }

        catatan.appendLine("-- POST --")
        runCatching { api.kirim(LaporanBaruDto(judul = "AC mati", body = "GKU 2 R305")) }
            .onSuccess { catatan.appendLine("hasil=$it") }
            .onFailure { catatan.appendLine("gagal: ${it.message}") }

        val teks = catatan.toString()
        println(teks)
        File("demo-p6-output.txt").writeText(teks)
    }
}
