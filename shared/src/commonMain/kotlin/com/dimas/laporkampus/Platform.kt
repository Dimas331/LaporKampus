package com.dimas.laporkampus

interface Platform {
    val name: String
    val nim: String
}

expect fun getPlatform(): Platform
