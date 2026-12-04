package com.dimas.laporkampus

import com.dimas.laporkampus.data.SumberLaporanPalsu
import com.dimas.laporkampus.data.ambilLaporan
import com.dimas.laporkampus.data.ambilRiwayat
import com.dimas.laporkampus.data.muatBeranda
import com.dimas.laporkampus.data.muatDetail
import com.dimas.laporkampus.data.pantauStatus
import com.dimas.laporkampus.data.peringatanSuhu
import com.dimas.laporkampus.model.NetworkResult
import com.dimas.laporkampus.model.StatusLaporan
import com.dimas.laporkampus.model.label
import com.dimas.laporkampus.model.pesan
import com.dimas.laporkampus.model.ringkas
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import java.io.File
import kotlin.system.measureTimeMillis
import kotlin.test.Test

class DemoP2Test {

    private suspend fun riwayat800(): List<String> {
        delay(800)
        return listOf("Dikirim 08.10", "Diterima 08.40")
    }

    @Test
    fun demo() = runBlocking {
        val sb = StringBuilder()

        val bersamaan = measureTimeMillis {
            val a = async { ambilLaporan(7) }
            val b = async { ambilRiwayat(7) }
            a.await(); b.await()
        }
        val berurutan = measureTimeMillis {
            ambilLaporan(7)
            ambilRiwayat(7)
        }
        sb.appendLine("Bersamaan: $bersamaan ms")
        sb.appendLine("Berurutan: $berurutan ms")

        val satuBaris800 = measureTimeMillis {
            async { ambilLaporan(7) }.await()
            async { riwayat800() }.await()
        }
        sb.appendLine("async{}.await() satu baris (800): $satuBaris800 ms")

        val satuBaris1500 = measureTimeMillis {
            async { ambilLaporan(7) }.await()
            async { ambilRiwayat(7) }.await()
        }
        sb.appendLine("async{}.await() satu baris (1500): $satuBaris1500 ms")

        val aliran = pantauStatus(7)
        val c1 = measureTimeMillis {
            aliran.collect { sb.appendLine("C1: ${it.label()}") }
        }
        val c2 = measureTimeMillis {
            aliran.collect { sb.appendLine("C2: ${it.label()}") }
        }
        sb.appendLine("collect1: $c1 ms")
        sb.appendLine("collect2: $c2 ms")

        sb.appendLine("-- filter -> map --")
        pantauStatus(7)
            .filter { it !is StatusLaporan.Baru }
            .map { it.label() }
            .collect { sb.appendLine("Notifikasi: $it") }

        sb.appendLine("-- SumberLaporanPalsu.pantau --")
        SumberLaporanPalsu().pantau(7).collect {
            sb.appendLine("${it.status.label()} | ${it.ringkas()}")
        }

        sb.appendLine("muatDetail: ${muatDetail(7).ringkas()}")

        val hasil: NetworkResult<String> = NetworkResult.Success("data laporan")
        sb.appendLine("NetworkResult: ${hasil.pesan()}")

        val latihan1 = measureTimeMillis { muatBeranda() }
        sb.appendLine("Latihan 1 (profil+postingan): $latihan1 ms")

        sb.appendLine("-- Latihan 2 --")
        peringatanSuhu().collect { sb.appendLine(it) }

        File("demo-output.txt").writeText(sb.toString())
    }
}
