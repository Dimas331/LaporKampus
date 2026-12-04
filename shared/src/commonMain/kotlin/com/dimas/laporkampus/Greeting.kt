package com.dimas.laporkampus

class Greeting {
    private val platform = getPlatform()

    fun greet(): String =
        "${sayHello("Dimas Zhafran Adiwiyoto")}\nNIM ${platform.nim} | ${platform.name}"
}
