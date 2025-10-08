package com.yanakudrinskaya.movie.data.dto

import com.yanakudrinskaya.movie.domain.models.Movie

class MoviesResponse (val searchType: String,
                      val expression: String,
                      val movies: List<MovieDto>) : Response()