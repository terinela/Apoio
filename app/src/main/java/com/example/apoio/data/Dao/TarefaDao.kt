package com.example.apoio.data.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.apoio.data.entity.TarefaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TarefaDao {

    @Insert
    suspend fun inserir(tarefa: TarefaEntity)

    @Query("SELECT * FROM tarefas")
    fun listarTarefas(): Flow<List<TarefaEntity>>
    @Query("""
        SELECT * FROM tarefas 
        WHERE titulo LIKE '%' || :texto || '%' 
        OR area LIKE '%' || :texto || '%'
    """)
    fun pesquisarTarefas(texto: String): Flow<List<TarefaEntity>>


}
