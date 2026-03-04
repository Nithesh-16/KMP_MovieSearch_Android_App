package org.example.kmp_moviesearch

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform