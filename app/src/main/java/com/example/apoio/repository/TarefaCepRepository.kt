package com.example.apoio.repository

import com.example.apoio.model.AddressResponse
import com.example.apoio.network.RetrofitInstance
import com.example.apoio.network.RetrofitInstance.api

class TarefaCepRepository {

    private val api = RetrofitInstance.api

    suspend fun buscarTarefasPorBairro(bairro: String): List<AddressResponse> {
        // TODO: Implementar a busca na API por bairro
        return listOf()
    }

    suspend fun buscarTarefasPorCep(ceps: List<String>): List<AddressResponse> {
        val lista = mutableListOf<AddressResponse>()
        for (cep in ceps) {
            try {
                val endereco = api.getAddress(cep)
                lista.add(endereco)
            } catch (e: Exception) {
                println("Erro ao buscar CEP $cep: ${e.message}")
                lista.add(AddressResponse(cep, "-", "-", "-", "-", "-", "-"))
            }
        }
        return lista
    }
}
