package com.yanakudrinskaya.movie.presentation.poster


class PosterPresenter(
    private val view: PosterView,
    private val url: String
) {

    fun onCreate() {
        view.setupPosterImage(url)
    }
}