package com.yanakudrinskaya.movie.di

import com.yanakudrinskaya.movie.data.MoviesRepositoryImpl
import com.yanakudrinskaya.movie.data.NamesRepositoryImpl
import com.yanakudrinskaya.movie.data.HistoryRepositoryImpl
import com.yanakudrinskaya.movie.data.converters.MovieCastConverter
import com.yanakudrinskaya.movie.data.converters.MovieDbConvertor
import com.yanakudrinskaya.movie.domain.api.MoviesRepository
import com.yanakudrinskaya.movie.domain.api.NamesRepository
import com.yanakudrinskaya.movie.domain.db.HistoryRepository

import org.koin.dsl.module

val repositoryModule = module {

    factory { MovieCastConverter() }

    factory<MoviesRepository> {
        MoviesRepositoryImpl(get(), get(), get(), get(), get())
    }

    single<NamesRepository> {
        NamesRepositoryImpl(get())
    }

    factory { MovieDbConvertor() }

    single<HistoryRepository> {
        HistoryRepositoryImpl(get(), get())
    }
}