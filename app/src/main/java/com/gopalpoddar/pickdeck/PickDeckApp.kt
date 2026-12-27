package com.gopalpoddar.pickdeck

import android.app.Application
import com.gopalpoddar.pickdeck.di.AppContainer

class PickDeckApplication: Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container  = AppContainer(this)
    }
}