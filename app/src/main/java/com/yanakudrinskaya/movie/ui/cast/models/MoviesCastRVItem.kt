package com.yanakudrinskaya.movie.ui.cast.models

import com.yanakudrinskaya.movie.core.ui.RVItem
import com.yanakudrinskaya.movie.domain.models.MovieCastPerson

sealed interface MoviesCastRVItem : RVItem {

    data class HeaderItem(
        val headerText: String,
    ) : MoviesCastRVItem

    data class PersonItem(
        val data: MovieCastPerson,
    ) : MoviesCastRVItem

}