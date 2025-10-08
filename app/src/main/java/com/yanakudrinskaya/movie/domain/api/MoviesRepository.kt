package com.yanakudrinskaya.movie.domain.api

import com.yanakudrinskaya.movie.domain.models.Movie
import com.yanakudrinskaya.movie.domain.models.MovieCast
import com.yanakudrinskaya.movie.domain.models.MovieDetails
import com.yanakudrinskaya.movie.utils.Resource
import kotlinx.coroutines.flow.Flow

interface MoviesRepository {
    suspend fun searchMovies(expression: String): Resource<List<Movie>>
    fun addMovieToFavorites(movie: Movie)
    fun removeMovieFromFavorites(movie: Movie)
    suspend fun getMovieDetails(movieId: String): Resource<MovieDetails>
    suspend fun getMovieCast(movieId: String): Resource<MovieCast>
}