package com.example.apphuaccachiyariel.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblyariel")
data class Mascota(

    @PrimaryKey
    val codigo: String,

    val nombre: String,
    val tipo: String,
    val edad: Int
)