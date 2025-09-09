package com.example.viacepng

import com.example.viacepng.model.Endereco
import retrofit2.Response
import retrofit2.http.GET

interface ViaCepApi {
    @GET("ws/30130000/json")
    suspend fun getEndereco(): Response<Endereco>
}