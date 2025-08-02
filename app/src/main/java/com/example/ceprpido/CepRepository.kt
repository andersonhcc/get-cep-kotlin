package com.example.ceprpido

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CepRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://viacep.com.br/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(ViaCepApi::class.java)

    suspend fun getCepInfo(cep: String): Result<CepInfo> {
        return try {
            val response = api.getCepInfo(cep)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
} 