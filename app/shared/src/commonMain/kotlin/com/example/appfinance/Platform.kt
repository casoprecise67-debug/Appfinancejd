package com.example.appfinance

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform