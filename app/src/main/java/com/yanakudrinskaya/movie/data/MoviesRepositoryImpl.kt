package com.yanakudrinskaya.movie.data

import com.yanakudrinskaya.movie.data.converters.MovieCastConverter
import com.yanakudrinskaya.movie.data.converters.MovieDbConvertor
import com.yanakudrinskaya.movie.data.db.AppDatabase
import com.yanakudrinskaya.movie.data.dto.MovieCastRequest
import com.yanakudrinskaya.movie.data.dto.MovieCastResponse
import com.yanakudrinskaya.movie.data.dto.MovieDetailsRequest
import com.yanakudrinskaya.movie.data.dto.MovieDetailsResponse
import com.yanakudrinskaya.movie.data.dto.MovieSearchRequest
import com.yanakudrinskaya.movie.data.dto.MoviesResponse
import com.yanakudrinskaya.movie.domain.api.MoviesRepository
import com.yanakudrinskaya.movie.domain.models.Movie
import com.yanakudrinskaya.movie.domain.models.MovieCast
import com.yanakudrinskaya.movie.domain.models.MovieDetails
import com.yanakudrinskaya.movie.utils.Resource

class MoviesRepositoryImpl(
    private val networkClient: NetworkClient,
    private val localStorage: LocalStorage,
    private val movieCastConverter: MovieCastConverter,
    private val appDatabase: AppDatabase,
    private val movieDbConvertor: MovieDbConvertor,
) : MoviesRepository {

    override suspend fun searchMovies(expression: String): Resource<List<Movie>> {
        val response = networkClient.doRequest(MovieSearchRequest(expression))
        return when (response.resultCode) {
            -1 -> {
                Resource.Error("Проверьте подключение к интернету")
            }
            200 -> {
                with(response as MoviesResponse) {
                    val data = response.movies.map {
                        Movie(it.id, it.resultType, it.image, it.title, it.description)
                    }
                    // Сохраняем список фильмов в базу данных
                    saveMovie(data)
                    Resource.Success(data)
                }
            }
            else -> {
                Resource.Error("Ошибка сервера")
            }
        }
    }

    override fun addMovieToFavorites(movie: Movie) {
        localStorage.addToFavorites(movie.id)
    }

    override fun removeMovieFromFavorites(movie: Movie) {
        localStorage.removeFromFavorites(movie.id)
    }

    override suspend fun getMovieDetails(movieId: String): Resource<MovieDetails> {
        val response = networkClient.doRequest(MovieDetailsRequest(movieId))
        return when (response.resultCode) {
            -1 -> {
                Resource.Error("Проверьте подключение к интернету")
            }
            200 -> {
                with(response as MovieDetailsResponse) {
                    Resource.Success(
                        MovieDetails(
                            id = id,
                            title = title,
                            imDbRating = imDbRating,
                            year = year,
                            countries = countries,
                            genres = genres,
                            directors = directors,
                            writers = writers,
                            stars = stars,
                            plot = plot,
                        )
                    )
                }
            }
            else -> {
                Resource.Error("Ошибка сервера")
            }
        }
    }

    override suspend fun getMovieCast(movieId: String): Resource<MovieCast> {
        val response = networkClient.doRequest(MovieCastRequest(movieId))
        return when (response.resultCode) {
            -1 -> {
                Resource.Error("Проверьте подключение к интернету")
            }
            200 -> {
                Resource.Success(
                    data = movieCastConverter.convert(response as MovieCastResponse)
                )
            }
            else -> {
                Resource.Error("Ошибка сервера")
            }
        }
    }

    private suspend fun saveMovie(movies: List<Movie>) {
        val movieEntities = movies.map { movie -> movieDbConvertor.map(movie) }
        appDatabase.movieDao().insertMovies(movieEntities)
    }
}