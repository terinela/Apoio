package com.example.apoio.network


import com.example.apoio.model.AddressResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

// Interface interna da API
interface AddressApi {
    @GET("{cep}/json/")
    suspend fun getAddress(@Path("cep") cep: String): AddressResponse
}

// RetrofitInstance corrigido
object RetrofitInstance {

    val api: AddressApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://viacep.com.br/ws/") // URL base do ViaCEP
            .addConverterFactory(GsonConverterFactory.create()) // converte JSON → Kotlin
            .build()
            .create(AddressApi::class.java) // cria implementação da interface
    }
}