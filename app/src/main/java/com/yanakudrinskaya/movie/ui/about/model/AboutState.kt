package com.yanakudrinskaya.movie.ui.about.model

import com.yanakudrinskaya.movie.domain.models.MovieDetails

sealed interface AboutState {

    data class Content(
        val movie: MovieDetails
    ) : AboutState

    data class Error(
        val message: String
    ) : AboutState

}