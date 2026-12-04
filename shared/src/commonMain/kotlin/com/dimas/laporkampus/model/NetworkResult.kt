package com.dimas.laporkampus.model

sealed class NetworkResult<out T> {
    data object Loading : NetworkResult<Nothing>()
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String) : NetworkResult<Nothing>()
}

fun <T> NetworkResult<T>.pesan(): String = when (this) {
    is NetworkResult.Loading -> "Memuat..."
    is NetworkResult.Success -> "Berhasil: $data"
    is NetworkResult.Error -> "Gagal: $message"
}
