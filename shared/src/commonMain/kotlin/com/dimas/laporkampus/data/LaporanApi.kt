package com.dimas.laporkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

// API publik tanpa kunci. Ganti dengan alamat server kelompok kalau sudah ada.
const val BASE_URL = "https://jsonplaceholder.typicode.com"

class LaporanApi(private val client: HttpClient) {
    suspend fun semua(): List<LaporanDto> =
        client.get("$BASE_URL/posts").body()

    suspend fun ambil(id: Int): LaporanDto =
        client.get("$BASE_URL/posts/$id").body()

    suspend fun kirim(baru: LaporanBaruDto): LaporanDto =
        client.post("$BASE_URL/posts") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Dialihkan ke alamat lain"
    in 400..499 -> "Permintaan salah di sisi klien"
    in 500..599 -> "Server sedang bermasalah"
    else -> "Kode tidak dikenal"
}
