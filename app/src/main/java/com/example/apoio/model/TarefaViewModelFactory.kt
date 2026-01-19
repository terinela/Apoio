package com.example.apoio.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.apoio.data.Dao.TarefaDao

class TarefaViewModelFactory(
    private val dao: TarefaDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TarefaViewModelBusca::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TarefaViewModelBusca(dao) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}
