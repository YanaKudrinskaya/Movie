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

    companion object {
        private const val TAG = "MoviesRepository"
    }

    override suspend fun searchMovies(expression: String): Resource<List<Movie>> {

        val response = networkClient.doRequest(MovieSearchRequest(expression))

        return when (response.resultCode) {
            -1 -> {
                Resource.Error("Проверьте подключение к интернету")
            }

            200 -> {
                try {
                    with(response as MoviesResponse) {
                        val moviesList = results
                        val data = moviesList.map { movieDto ->
                            Movie(
                                id = movieDto.id,
                                resultType = movieDto.resultType,
                                image = movieDto.image,
                                title = movieDto.title,
                                description = movieDto.description
                            )
                        }
                        saveMovie(data)
                        Resource.Success(data)
                    }
                } catch (e: ClassCastException) {
                    Resource.Error("Ошибка формата данных")
                } catch (e: NullPointerException) {
                    Resource.Error("Ошибка обработки данных")
                } catch (e: Exception) {
                    Resource.Error("Неожиданная ошибка")
                }
            }

            else -> {
                Resource.Error("Ошибка сервера (код: ${response.resultCode})")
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
                try {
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
                } catch (e: Exception) {
                    Resource.Error("Ошибка обработки данных фильма")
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
                try {
                    Resource.Success(
                        data = movieCastConverter.convert(response as MovieCastResponse)
                    )
                } catch (e: Exception) {
                    Resource.Error("Ошибка обработки данных актерского состава")
                }
            }

            else -> {
                Resource.Error("Ошибка сервера")
            }
        }
    }

    private suspend fun saveMovie(movies: List<Movie>) {
        try {
            val movieEntities = movies.map { movie -> movieDbConvertor.map(movie) }
            appDatabase.movieDao().insertMovies(movieEntities)
        } catch (e: Exception) {
        }
    }
}