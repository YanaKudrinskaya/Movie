package com.yanakudrinskaya.movie.data.converters

import com.yanakudrinskaya.movie.data.db.entity.MovieEntity
import com.yanakudrinskaya.movie.domain.models.Movie

class MovieDbConvertor {

    fun map(movie: Movie): MovieEntity {
        return MovieEntity(movie.id, movie.resultType, movie.image, movie.title, movie.description)
    }

    fun map(movie: MovieEntity): Movie {
        return Movie(movie.id, movie.resultType, movie.image, movie.title, movie.description)
    }
}