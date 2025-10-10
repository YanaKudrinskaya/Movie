package com.yanakudrinskaya.movie.data.network

import com.yanakudrinskaya.movie.data.dto.MovieCastResponse
import com.yanakudrinskaya.movie.data.dto.MovieDetailsResponse
import com.yanakudrinskaya.movie.data.dto.MoviesResponse
import com.yanakudrinskaya.movie.data.dto.NamesSearchResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface IMDbApi {

    @GET("/en/API/SearchMovie/$APIKEY/{expression}")
    fun searchMovies(@Path("expression") expression: String): Call<MoviesResponse>

    @GET("/en/API/Title/$APIKEY/{movie_id}")
    fun getMovieDetails(@Path("movie_id") movieId: String): Call<MovieDetailsResponse>

    @GET("/en/API/FullCast/$APIKEY/{movie_id}")
    fun getFullCast(@Path("movie_id") movieId: String): Call<MovieCastResponse>

    @GET("/en/API/SearchName/$APIKEY/{expression}")
    suspend fun searchNames(@Path("expression") expression: String): NamesSearchResponse

    companion object {
        private const val APIKEY = "k_zcuw1ytf"
    }
}