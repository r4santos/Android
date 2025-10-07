package com.example.consumerdragonballapi12302090.model

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface DragonBallApi {
    @GET("api/characters/{id}")
    suspend fun getDragonBall(@Path("id") id: String) : Response<DragonBall>
}