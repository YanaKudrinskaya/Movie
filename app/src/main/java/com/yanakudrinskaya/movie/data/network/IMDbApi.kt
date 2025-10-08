package com.yanakudrinskaya.movie.data.network

import com.yanakudrinskaya.movie.data.dto.MovieCastResponse
import com.yanakudrinskaya.movie.data.dto.MovieDetailsResponse
import com.yanakudrinskaya.movie.data.dto.MoviesResponse
import com.yanakudrinskaya.movie.data.dto.NamesSearchResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface IMDbApi {

    @GET("/en/API/SearchMovie/k_zcuw1ytf/{expression}")
    fun searchMovies(@Path("expression") expression: String): MoviesResponse

    @GET("/en/API/Title/YOUR_API_KEY/{movie_id}")
    fun getMovieDetails(@Path("movie_id") movieId: String): MovieDetailsResponse

    @GET("/en/API/FullCast/YOUR_API_KEY/{movie_id}")
    fun getFullCast(@Path("movie_id") movieId: String): MovieCastResponse

    @GET("/en/API/SearchName/YOUR_API_KEY/{expression}")
    suspend fun searchNames(@Path("expression") expression: String): NamesSearchResponse
}