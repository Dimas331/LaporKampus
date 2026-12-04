package com.dimas.laporkampus

class JVMPlatform : Platform {
    override val name: String = "Desktop (Java ${System.getProperty("java.version")})"
    override val nim: String = "124140029"
}

actual fun getPlatform(): Platform = JVMPlatform()
