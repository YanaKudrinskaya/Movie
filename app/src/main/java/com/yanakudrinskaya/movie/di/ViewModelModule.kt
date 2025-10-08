package com.yanakudrinskaya.movie.di

import com.yanakudrinskaya.movie.presentation.movies.MoviesSearchViewModel
import com.yanakudrinskaya.movie.presentation.names.NamesViewModel
import com.yanakudrinskaya.movie.presentation.history.HistoryViewModel
import com.yanakudrinskaya.movie.ui.about.view_model.AboutViewModel
import com.yanakudrinskaya.movie.ui.poster.PosterViewModel
import com.yanakudrinskaya.movie.ui.cast.view_model.MoviesCastViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {

    viewModel {
        MoviesSearchViewModel(get())
    }

    viewModel {(posterUrl: String) ->
        PosterViewModel(posterUrl)
    }

    viewModel {(movieId: String) ->
        AboutViewModel(movieId, get())
    }

    viewModel {(movieId: String) ->
        MoviesCastViewModel(movieId, get())
    }

    viewModel {
        NamesViewModel(androidContext(), get())
    }

    viewModel {
        HistoryViewModel(androidContext(), get())
    }

}