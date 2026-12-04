package com.dimas.laporkampus.nav

import kotlinx.serialization.Serializable

// Rute bertipe: kesalahan ketik ketahuan saat compile, bukan saat crash.
@Serializable object RuteBeranda
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteForm
@Serializable object RuteAsisten
@Serializable object RuteProfil
