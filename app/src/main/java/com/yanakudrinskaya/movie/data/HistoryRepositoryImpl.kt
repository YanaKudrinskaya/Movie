package com.yanakudrinskaya.movie.data

import com.yanakudrinskaya.movie.data.converters.MovieDbConvertor
import com.yanakudrinskaya.movie.data.db.AppDatabase
import com.yanakudrinskaya.movie.data.db.entity.MovieEntity
import com.yanakudrinskaya.movie.domain.db.HistoryRepository
import com.yanakudrinskaya.movie.domain.models.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class HistoryRepositoryImpl(
    private val appDatabase: AppDatabase,
    private val movieDbConvertor: MovieDbConvertor,
) : HistoryRepository {

    override fun historyMovies(): Flow<List<Movie>> = flow {
        val movies = appDatabase.movieDao().getMovies()
        emit(convertFromMovieEntity(movies))
    }

    private fun convertFromMovieEntity(movies: List<MovieEntity>): List<Movie> {
        return movies.map { movie -> movieDbConvertor.map(movie) }
    }
}