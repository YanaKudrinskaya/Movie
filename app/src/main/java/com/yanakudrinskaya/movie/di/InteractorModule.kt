package com.yanakudrinskaya.movie.di

import com.yanakudrinskaya.movie.domain.db.HistoryInteractor
import com.yanakudrinskaya.movie.domain.api.MoviesInteractor
import com.yanakudrinskaya.movie.domain.api.NamesInteractor
import com.yanakudrinskaya.movie.domain.impl.MoviesInteractorImpl
import com.yanakudrinskaya.movie.domain.impl.NamesInteractorImpl
import com.yanakudrinskaya.movie.domain.impl.HistoryInteractorImpl
import org.koin.dsl.module

val interactorModule = module {

    factory<MoviesInteractor> {
        MoviesInteractorImpl(get())
    }

    single<NamesInteractor> {
        NamesInteractorImpl(get())
    }

    single<HistoryInteractor> {
        HistoryInteractorImpl(get())
    }

}