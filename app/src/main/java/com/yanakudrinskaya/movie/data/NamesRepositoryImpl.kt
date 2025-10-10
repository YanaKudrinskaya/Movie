package com.yanakudrinskaya.movie.data

import com.yanakudrinskaya.movie.data.dto.NamesSearchRequest
import com.yanakudrinskaya.movie.data.dto.NamesSearchResponse
import com.yanakudrinskaya.movie.domain.api.NamesRepository
import com.yanakudrinskaya.movie.domain.models.Person
import com.yanakudrinskaya.movie.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class NamesRepositoryImpl(private val networkClient: NetworkClient) : NamesRepository {

    override fun searchNames(expression: String): Flow<Resource<List<Person>>> = flow {
        val response = networkClient.doRequest(NamesSearchRequest(expression))
        when (response.resultCode) {
            -1 -> {
                emit(Resource.Error("Проверьте подключение к интернету"))
            }
            200 -> {
                try {
                    with(response as NamesSearchResponse) {
                        val personsList = results

                        val data = personsList.map { personDto ->
                            Person(
                                id = personDto.id,
                                name = personDto.title,
                                description = personDto.description,
                                photoUrl = personDto.image
                            )
                        }
                        emit(Resource.Success(data))
                    }
                } catch (e: ClassCastException) {
                    emit(Resource.Error("Ошибка формата данных"))
                } catch (e: NullPointerException) {
                    emit(Resource.Error("Ошибка обработки данных"))
                } catch (e: Exception) {
                    emit(Resource.Error("Неожиданная ошибка"))
                }
            }
            else -> {
                emit(Resource.Error("Ошибка сервера (код: ${response.resultCode})"))
            }
        }
    }
}