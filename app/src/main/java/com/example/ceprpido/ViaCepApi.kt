package com.example.ceprpido

import retrofit2.http.GET
import retrofit2.http.Path

interface ViaCepApi {
    @GET("ws/{cep}/json/")
    suspend fun getCepInfo(@Path("cep") cep: String): CepInfo
} 