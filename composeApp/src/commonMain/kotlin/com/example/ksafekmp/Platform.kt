package com.example.ksafekmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform