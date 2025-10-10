package com.yanakudrinskaya.movie.data.dto

class MoviesResponse (val searchType: String,
                      val expression: String,
                      val results: List<MovieDto>) : Response()