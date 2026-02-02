package com.example.apoio.repository

import com.example.apoio.model.AddressResponse
import com.example.apoio.network.RetrofitInstance

class TarefaCepRepository {

    suspend fun buscarTarefasPorCep(cep: String): AddressResponse {
        return try {
            RetrofitInstance.api.getAddress(cep)
        } catch (e: Exception) {
            AddressResponse(
                cep = cep, logradouro = "-", complemento = "-", bairro = "-",
                localidade = "-", uf = "-", ddd = "-"
            )
        }
    }

    suspend fun buscarTarefasPorBairro(bairro: String): List<AddressResponse> {
        // Aqui você pode implementar a lógica real para buscar por bairro
        return listOf()
    }
}
