package com.yanakudrinskaya.movie.utils

import android.app.Application
import android.content.Context
import com.yanakudrinskaya.movie.data.LocalStorage
import com.yanakudrinskaya.movie.data.MoviesRepositoryImpl
import com.yanakudrinskaya.movie.data.network.RetrofitNetworkClient
import com.yanakudrinskaya.movie.domain.api.MoviesInteractor
import com.yanakudrinskaya.movie.domain.api.MoviesRepository
import com.yanakudrinskaya.movie.domain.impl.MoviesInteractorImpl
import com.yanakudrinskaya.movie.presentation.movies.MoviesSearchViewModel
import com.yanakudrinskaya.movie.presentation.poster.PosterPresenter
import com.yanakudrinskaya.movie.presentation.poster.PosterView

object Creator {
//    private fun getMoviesRepository(context: Context): MoviesRepository {
//        return MoviesRepositoryImpl(RetrofitNetworkClient(context), LocalStorage(context.getSharedPreferences("local_storage", Context.MODE_PRIVATE)),)
//    }
//
//    fun provideMoviesInteractor(context: Context): MoviesInteractor {
//        return MoviesInteractorImpl(getMoviesRepository(context))
//    }
//
////    fun provideMoviesSearchPresenter(application: Application): MoviesSearchViewModel {
////        return MoviesSearchViewModel(application)
////    }
//
//    fun providePosterPresenter(posterView: PosterView, url: String): PosterPresenter {
//        return PosterPresenter(posterView, url)
//    }
}