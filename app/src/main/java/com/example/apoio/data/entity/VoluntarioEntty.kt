package com.example.apoio.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "voluntarios")
data class VoluntarioEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val telefone: String,
    val area: String
)