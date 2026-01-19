package com.example.apoio.repository

import com.example.apoio.model.AddressResponse
import com.example.apoio.network.RetrofitInstance

class AddressRepository {

    suspend fun getAddress(cep: String): AddressResponse {
        return RetrofitInstance.api.getAddress(cep)
    }
}