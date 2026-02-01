package com.example.apoio.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apoio.network.RetrofitInstance
import kotlinx.coroutines.launch
import android.util.Log

class TarefaCepViewModel : ViewModel() {

    var tarefas by mutableStateOf(listOf<AddressResponse>())
        private set

    var erro by mutableStateOf<String?>(null)
        private set

    var carregando by mutableStateOf(false)
        private set

    fun buscarTarefas(ceps: List<String>) {
        viewModelScope.launch {
            carregando = true
            val listaTemp = mutableListOf<AddressResponse>()
            var mensagemErro: String? = null

            for (cep in ceps) {
                try {
                    val endereco = RetrofitInstance.api.getAddress(cep)
                    listaTemp.add(endereco)
                } catch (e: Exception) {
                    Log.e("TarefaCepViewModel", "Erro ao buscar CEP $cep", e)
                    listaTemp.add(AddressResponse(cep, "-", "-", "-", "-", "-", "-"))
                    mensagemErro = "Alguns CEPs não puderam ser carregados."
                }
            }

            tarefas = listaTemp
            erro = mensagemErro
            carregando = false
        }
    }
}
