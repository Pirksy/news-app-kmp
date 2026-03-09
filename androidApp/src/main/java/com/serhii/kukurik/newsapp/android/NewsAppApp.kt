package com.serhii.kukurik.newsapp.android

import android.app.Application
import com.serhii.kukurik.newsapp.android.di.databaseModule
import com.serhii.kukurik.newsapp.android.di.viewModelsModule
import com.serhii.kukurik.newsapp.di.sharedKoinModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class NewsAppApp : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModules + viewModelsModule + databaseModule

        startKoin {
            androidContext(this@NewsAppApp)
            modules(modules)
        }
    }
}