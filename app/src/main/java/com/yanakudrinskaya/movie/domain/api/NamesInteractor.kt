package com.yanakudrinskaya.movie.domain.api

import com.yanakudrinskaya.movie.domain.models.Person
import kotlinx.coroutines.flow.Flow

interface NamesInteractor {
    fun searchNames(expression: String): Flow<Pair<List<Person>?, String?>>
}
