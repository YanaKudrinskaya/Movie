package com.yanakudrinskaya.movie.domain.api

import com.yanakudrinskaya.movie.domain.models.Person
import com.yanakudrinskaya.movie.utils.Resource
import kotlinx.coroutines.flow.Flow

interface NamesRepository {

    fun searchNames(expression: String): Flow<Resource<List<Person>>>
}