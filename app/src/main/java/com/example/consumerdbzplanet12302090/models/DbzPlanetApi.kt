package com.example.consumerdbzplanet12302090.models

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DbzPlanetApi {
    @GET("api/planets/{id}")
    suspend fun getDbzPlanet(@Path("id") id: String) : Response<DbzPlanet>
}