package com.yanakudrinskaya.movie.domain.db

import com.yanakudrinskaya.movie.domain.models.Movie
import kotlinx.coroutines.flow.Flow

interface HistoryInteractor {

    fun historyMovies(): Flow<List<Movie>>
}