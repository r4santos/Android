package com.example.consumerferiado12302090

import com.example.consumerferiado12302090.model.Feriado
import retrofit2.Response
import retrofit2.http.GET

interface ConsumerApi {
    @GET("api/feriados/v1/2025")
    suspend fun getFeriado(): Response<List<Feriado>>
}