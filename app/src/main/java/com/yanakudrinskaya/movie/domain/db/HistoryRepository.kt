package com.yanakudrinskaya.movie.domain.db

import com.yanakudrinskaya.movie.domain.models.Movie
import kotlinx.coroutines.flow.Flow

interface HistoryRepository {

    fun historyMovies(): Flow<List<Movie>>

}