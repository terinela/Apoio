package com.example.apoio.model



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apoio.data.Dao.TarefaDao
import com.example.apoio.data.entity.TarefaEntity
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TarefaViewModelBusca(
    private val dao: TarefaDao
) : ViewModel() {

    private val _textoBusca = MutableStateFlow("")
    val tarefas: StateFlow<List<TarefaEntity>> =
        _textoBusca
            .flatMapLatest { texto ->
                if (texto.isBlank()) {
                    dao.listarTarefas()
                } else {
                    dao.pesquisarTarefas(texto)
                }
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    fun pesquisar(texto: String) {
        _textoBusca.value = texto
    }
}
