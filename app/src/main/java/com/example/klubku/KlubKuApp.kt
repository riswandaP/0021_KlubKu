package com.example.klubku

import android.app.Application
import com.example.klubku.repositori.AppContainer

class KlubKuApp : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
