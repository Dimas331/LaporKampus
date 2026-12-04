package com.dimas.laporkampus.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

// Pindah tab tanpa menumpuk back stack.
// Ketiga opsi ini selalu dipakai bersama untuk menu bawah.
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

data class Tab(val label: String, val ikon: String, val rute: Any)

// Ikon Material tidak tersedia di proyek ini, jadi memakai teks sederhana.
val TAB = listOf(
    Tab("Beranda", "\u2302", RuteBeranda),
    Tab("Asisten", "\u2699", RuteAsisten),
    Tab("Profil", "\u263A", RuteProfil),
)
