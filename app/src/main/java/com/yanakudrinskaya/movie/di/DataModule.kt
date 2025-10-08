package com.yanakudrinskaya.movie.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import com.yanakudrinskaya.movie.data.LocalStorage
import com.yanakudrinskaya.movie.data.NetworkClient
import com.yanakudrinskaya.movie.data.db.AppDatabase
import com.yanakudrinskaya.movie.data.network.IMDbApi
import com.yanakudrinskaya.movie.data.network.RetrofitNetworkClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {

    single<IMDbApi> {
        Retrofit.Builder()
            .baseUrl("https://tv-api.com")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IMDbApi::class.java)
    }

    single {
        androidContext()
            .getSharedPreferences("local_storage", Context.MODE_PRIVATE)
    }

    factory { Gson() }

    single<NetworkClient> {
        RetrofitNetworkClient(get(), androidContext())
    }

    single<LocalStorage> {
        LocalStorage(get())
    }

    single {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "database.db")
            .build()
    }

}