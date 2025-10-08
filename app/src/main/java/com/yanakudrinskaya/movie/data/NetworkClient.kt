package com.yanakudrinskaya.movie.data

import com.yanakudrinskaya.movie.data.dto.Response

interface NetworkClient {
    suspend fun doRequest(dto: Any): Response
    //suspend fun doRequestSuspend(dto: Any): Response
}