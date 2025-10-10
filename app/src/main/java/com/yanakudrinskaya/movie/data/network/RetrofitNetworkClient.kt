package com.yanakudrinskaya.movie.data.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.yanakudrinskaya.movie.data.NetworkClient
import com.yanakudrinskaya.movie.data.dto.MovieCastRequest
import com.yanakudrinskaya.movie.data.dto.MovieDetailsRequest
import com.yanakudrinskaya.movie.data.dto.MovieSearchRequest
import com.yanakudrinskaya.movie.data.dto.NamesSearchRequest
import com.yanakudrinskaya.movie.data.dto.Response
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Call
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class RetrofitNetworkClient(
    private val imdbService: IMDbApi,
    private val context: Context
) : NetworkClient {
    override suspend fun doRequest(dto: Any): Response {
        if (!isConnected()) {
            return Response().apply { resultCode = -1 }
        }
        return withContext(Dispatchers.IO) {
            try {
                val response = when (dto) {
                    is NamesSearchRequest -> {
                        try {
                            val result = imdbService.searchNames(dto.expression)
                            result.apply {
                                resultCode = 200
                            }
                        } catch (e: Exception) {
                            Response().apply { resultCode = 500 }
                        }
                    }


                    is MovieSearchRequest -> {
                        executeCall(imdbService.searchMovies(dto.expression))
                    }

                    is MovieDetailsRequest -> {
                        executeCall(imdbService.getMovieDetails(dto.movieId))
                    }

                    is MovieCastRequest -> {
                        executeCall(imdbService.getFullCast(dto.movieId))
                    }

                    else -> {
                        return@withContext Response().apply { resultCode = 400 }
                    }
                }
                response

            } catch (e: Exception) {
                Response().apply { resultCode = 500 }
            }
        }
    }

    private fun <T : Response> executeCall(call: Call<T>): T {
        return try {
            val response = call.execute()
            if (response.isSuccessful) {
                val body = response.body()
                body?.apply {
                    resultCode = response.code()
                }
                    ?: Response().apply { resultCode = response.code() }
            } else {
                Response().apply { resultCode = response.code() }
            }
        } catch (e: SocketTimeoutException) {
            Response().apply { resultCode = 408 }
        } catch (e: UnknownHostException) {
            Response().apply { resultCode = -1 }
        } catch (e: Exception) {
            Response().apply { resultCode = 500 }
        } as T
    }

    private fun isConnected(): Boolean {
        return try {
            val connectivityManager = context.getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager
            val capabilities =
                connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
            capabilities != null && (
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
                    )
        } catch (e: Exception) {
            false
        }
    }
}