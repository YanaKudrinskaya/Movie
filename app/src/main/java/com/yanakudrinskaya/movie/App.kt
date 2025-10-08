package com.yanakudrinskaya.movie

import android.app.Application
import com.yanakudrinskaya.movie.di.dataModule
import com.yanakudrinskaya.movie.di.interactorModule
import com.yanakudrinskaya.movie.di.repositoryModule
import com.yanakudrinskaya.movie.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(dataModule, repositoryModule, interactorModule, viewModelModule)
        }

    }
}