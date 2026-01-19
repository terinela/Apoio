package com.example.apoio.repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.apoio.data.Dao.TarefaDao
import com.example.apoio.data.Dao.UsuarioDao
import com.example.apoio.data.Dao.VoluntarioDao
import com.example.apoio.data.entity.TarefaEntity
import com.example.apoio.data.entity.UsuarioEntity
import com.example.apoio.data.entity.VoluntarioEntity

// Atualize a versão sempre que alterar entidades
@Database(
    entities = [
        TarefaEntity::class,
        UsuarioEntity::class,
        VoluntarioEntity::class
    ],
    version = 3 // Aumente para 2, 3 etc se modificar schema
)
abstract class ApoioDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun tarefaDao(): TarefaDao
    abstract fun voluntarioDao(): VoluntarioDao

    companion object {
        @Volatile
        private var INSTANCE: ApoioDatabase? = null

        fun getDatabase(context: Context): ApoioDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ApoioDatabase::class.java,
                    "apoio_db"
                )
                    // Resolve conflitos de schema durante o desenvolvimento
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
