package com.dimas.laporkampus.data

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

// Hands-on 1: mengambil profil dan postingan bersamaan (target ~1000 ms, bukan 1800 ms)
data class Profil(val nama: String)
data class Postingan(val judul: String)

suspend fun ambilProfil(): Profil {
    delay(800)
    return Profil("Dimas Zhafran Adiwiyoto")
}

suspend fun ambilPostingan(): List<Postingan> {
    delay(1000)
    return listOf(Postingan("Halo ITERA"), Postingan("LaporKampus"))
}

suspend fun muatBeranda() = coroutineScope {
    val profil = async { ambilProfil() }
    val postingan = async { ambilPostingan() }
    profil.await() to postingan.await()
}

// Hands-on 2: menyaring suhu di atas 30 lalu mengubahnya jadi pesan peringatan
fun suhuAliran(): Flow<Int> = flow {
    emit(28)
    emit(31)
    emit(35)
    emit(30)
}

fun peringatanSuhu(): Flow<String> =
    suhuAliran()
        .filter { it > 30 }
        .map { "Suhu $it derajat, terlalu panas!" }
