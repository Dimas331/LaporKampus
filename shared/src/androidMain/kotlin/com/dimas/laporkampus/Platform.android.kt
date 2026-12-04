package com.dimas.laporkampus

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
    override val nim: String = "124140029"
}

actual fun getPlatform(): Platform = AndroidPlatform()
