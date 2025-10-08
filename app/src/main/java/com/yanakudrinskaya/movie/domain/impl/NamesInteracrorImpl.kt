package com.yanakudrinskaya.movie.domain.impl

import com.yanakudrinskaya.movie.domain.api.NamesInteractor
import com.yanakudrinskaya.movie.domain.api.NamesRepository
import com.yanakudrinskaya.movie.domain.models.Person
import com.yanakudrinskaya.movie.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NamesInteractorImpl(private val repository: NamesRepository) : NamesInteractor {

    override fun searchNames(expression: String): Flow<Pair<List<Person>?, String?>> {
        return repository.searchNames(expression).map { result ->
            when(result) {
                is Resource.Success -> {
                    Pair(result.data, null)
                }
                is Resource.Error -> {
                    Pair(null, result.message)
                }
            }
        }
    }
}