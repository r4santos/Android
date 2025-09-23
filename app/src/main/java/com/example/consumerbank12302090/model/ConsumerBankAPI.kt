package com.example.consumerbank12302090.model

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ConsumerBankAPI {
    @GET("api/banks/v1/{code}")
    suspend fun getBank(@Path("code") code: String) : Response<Bank>
}