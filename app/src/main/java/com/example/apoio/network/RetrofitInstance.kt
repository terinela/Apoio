package com.example.apoio.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import com.example.apoio.model.AddressResponse

interface AddressApi {
    @GET("{cep}/json/")
    suspend fun getAddress(@Path("cep") cep: String): AddressResponse
}

object RetrofitInstance {
    val api: AddressApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://viacep.com.br/ws/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AddressApi::class.java)
    }
}
