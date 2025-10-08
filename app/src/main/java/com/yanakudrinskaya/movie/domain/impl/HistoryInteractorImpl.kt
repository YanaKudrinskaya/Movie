package com.yanakudrinskaya.movie.domain.impl

import com.yanakudrinskaya.movie.domain.db.HistoryInteractor
import com.yanakudrinskaya.movie.domain.db.HistoryRepository
import com.yanakudrinskaya.movie.domain.models.Movie
import kotlinx.coroutines.flow.Flow

class HistoryInteractorImpl(
    private val historyRepository: HistoryRepository
) : HistoryInteractor {

    override fun historyMovies(): Flow<List<Movie>> {
        return historyRepository.historyMovies()
    }
}