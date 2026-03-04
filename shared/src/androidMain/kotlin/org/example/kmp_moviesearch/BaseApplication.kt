package org.example.kmp_moviesearch

import android.app.Application
import org.example.kmp_moviesearch.di.initKoin

class BaseApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}