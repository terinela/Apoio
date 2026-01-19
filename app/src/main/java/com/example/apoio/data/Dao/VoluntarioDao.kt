package com.example.apoio.data.Dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.apoio.data.entity.VoluntarioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VoluntarioDao {

    @Query("SELECT * FROM voluntarios")
    fun listarVoluntarios(): Flow<List<VoluntarioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun sava(voluntario: VoluntarioEntity)
    //suspend fun inserir(voluntario: VoluntarioEntity)
}
