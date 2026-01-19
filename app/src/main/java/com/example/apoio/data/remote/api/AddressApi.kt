package com.example.apoio.data.remote.api

import com.example.apoio.model.AddressResponse
import retrofit2.http.GET
import retrofit2.http.Path



    interface AddressApi {

        @GET("{cep}/json/")
        suspend fun getAddress(
            @Path("cep") cep: String
        ): AddressResponse
    }
