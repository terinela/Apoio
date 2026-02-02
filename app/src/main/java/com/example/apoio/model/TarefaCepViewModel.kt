package com.example.apoio.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apoio.repository.TarefaCepRepository
import kotlinx.coroutines.launch
import android.util.Log

class TarefaCepViewModel : ViewModel() {

    private val repository = TarefaCepRepository()

    var tarefas by mutableStateOf(listOf<AddressResponse>())
        private set

    var erro by mutableStateOf<String?>(null)
        private set

    var carregando by mutableStateOf(false)
        private set

    // Buscar CEPs
    fun buscarTarefas(ceps: List<String>) {
        viewModelScope.launch {
            carregando = true
            val listaTemp = mutableListOf<AddressResponse>()
            for (cep in ceps) {
                try {
                    val endereco = repository.buscarTarefasPorCep(cep)
                    listaTemp.add(endereco)
                } catch (e: Exception) {
                    Log.e("TarefaCepViewModel", "Erro ao buscar CEP $cep", e)
                    listaTemp.add(AddressResponse(cep, "-", "-", "-", "-", "-", "-"))
                    erro = "Alguns CEPs não puderam ser carregados."
                }
            }
            tarefas = listaTemp
            carregando = false
        }
    }

    // Buscar por bairro
    fun pesquisarPorBairro(bairro: String) {
        viewModelScope.launch {
            carregando = true
            try {
                tarefas = repository.buscarTarefasPorBairro(bairro)
                erro = null
            } catch (e: Exception) {
                erro = "Erro ao buscar tarefas"
            }
            carregando = false
        }
    }
}
